package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cra extends bh9 {
    public final Context c;
    public dxb d;
    public ArrayList e;
    public final nsa f;

    public cra(nsa nsaVar, Context context) {
        this.f = nsaVar;
        this.c = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    @Override
    public final int b() {
        dxb dxbVar = this.d;
        if (dxbVar != null && dxbVar.participants.participants.isEmpty()) {
            return 1;
        }
        dxb dxbVar2 = this.d;
        if (dxbVar2 != null) {
            return dxbVar2.participants.participants.size();
        }
        return 0;
    }

    @Override
    public final int d(int i) {
        dxb dxbVar = this.d;
        if (dxbVar != null && dxbVar.participants.participants.isEmpty()) {
            return 20;
        }
        return 21;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        TLRPC.ChatParticipant chatParticipant;
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        nsa nsaVar = this.f;
        e eVar = nsaVar.k1;
        View view = ci9Var.a;
        if (view instanceof q9f) {
            q9f q9fVar = (q9f) view;
            boolean isEmpty = this.e.isEmpty();
            dxb dxbVar = this.d;
            if (!isEmpty) {
                chatParticipant = dxbVar.participants.participants.get(((Integer) this.e.get(i)).intValue());
            } else {
                chatParticipant = dxbVar.participants.participants.get(i);
            }
            if (chatParticipant != null) {
                boolean z9 = true;
                if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                    TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                    String str2 = channelParticipant.rank;
                    if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = fj6.M0(2131752356, "ChannelCreator");
                        }
                        z7 = true;
                        z8 = true;
                        z6 = false;
                    } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = fj6.M0(2131752457, "ChannelAdmin");
                        }
                        if (channelParticipant.promoted_by == eVar.getUserConfig().e()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z7 = true;
                        z8 = false;
                    } else {
                        z6 = false;
                        z7 = false;
                        z8 = false;
                    }
                    boolean z10 = z8;
                    z3 = z6;
                    z = z7;
                    z2 = z10;
                    str = str2;
                } else {
                    String str3 = chatParticipant.rank;
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantCreator) {
                        if (TextUtils.isEmpty(str3)) {
                            str3 = fj6.M0(2131752356, "ChannelCreator");
                        }
                        str = str3;
                        z = true;
                        z2 = true;
                        z3 = false;
                    } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        if (TextUtils.isEmpty(str3)) {
                            str3 = fj6.M0(2131752457, "ChannelAdmin");
                        }
                        if (chatParticipant.inviter_id == eVar.getUserConfig().e()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z3 = z4;
                        str = str3;
                        z = true;
                        z2 = false;
                    } else {
                        str = str3;
                        z = false;
                        z2 = false;
                        z3 = false;
                    }
                }
                k2d b2 = eVar.getMessagesController().b2(Long.valueOf(chatParticipant.user_id));
                if (faf.D(b2) && qe2.h(eVar.getMessagesController().O0(Long.valueOf(-nsaVar.c1)))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                q9fVar.a(str, z, z2, z5, new tz5(this, b2, str, z, z2, z3, (byte) 2));
                if (i == this.d.participants.participants.size() - 1) {
                    z9 = false;
                }
                q9fVar.e(b2, null, null, z9);
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        nsa nsaVar = this.f;
        if (i == 20) {
            nj G = nsa.G(7, nsaVar.c1, nsaVar.u1, this.c);
            G.setLayoutParams(new oh9(-1, -1));
            return new ci9(G);
        }
        q9f q9fVar = new q9f(9, 0, nsaVar.u1, this.c, true, false);
        q9fVar.setLayoutParams(new oh9(-1, -2));
        return new ci9(q9fVar);
    }
}
