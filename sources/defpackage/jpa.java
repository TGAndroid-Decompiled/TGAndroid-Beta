package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class jpa extends jf9 {
    public final Context c;
    public vub d;
    public ArrayList e;
    public final uqa f;

    public jpa(uqa uqaVar, Context context) {
        this.f = uqaVar;
        this.c = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    @Override
    public final int b() {
        vub vubVar = this.d;
        if (vubVar != null && vubVar.participants.participants.isEmpty()) {
            return 1;
        }
        vub vubVar2 = this.d;
        if (vubVar2 != null) {
            return vubVar2.participants.participants.size();
        }
        return 0;
    }

    @Override
    public final int d(int i) {
        vub vubVar = this.d;
        if (vubVar != null && vubVar.participants.participants.isEmpty()) {
            return 20;
        }
        return 21;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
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
        uqa uqaVar = this.f;
        e eVar = uqaVar.k1;
        View view = kg9Var.a;
        if (view instanceof y5f) {
            y5f y5fVar = (y5f) view;
            boolean isEmpty = this.e.isEmpty();
            vub vubVar = this.d;
            if (!isEmpty) {
                chatParticipant = vubVar.participants.participants.get(((Integer) this.e.get(i)).intValue());
            } else {
                chatParticipant = vubVar.participants.participants.get(i);
            }
            if (chatParticipant != null) {
                boolean z9 = true;
                if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                    TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                    String str2 = channelParticipant.rank;
                    if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = ki6.M0(2131752356, "ChannelCreator");
                        }
                        z7 = true;
                        z8 = true;
                        z6 = false;
                    } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = ki6.M0(2131752457, "ChannelAdmin");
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
                            str3 = ki6.M0(2131752356, "ChannelCreator");
                        }
                        str = str3;
                        z = true;
                        z2 = true;
                        z3 = false;
                    } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        if (TextUtils.isEmpty(str3)) {
                            str3 = ki6.M0(2131752457, "ChannelAdmin");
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
                qzc b2 = eVar.getMessagesController().b2(Long.valueOf(chatParticipant.user_id));
                if (n6f.D(b2) && pe2.h(eVar.getMessagesController().O0(Long.valueOf(-uqaVar.c1)))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                y5fVar.a(str, z, z2, z5, new sz5(this, b2, str, z, z2, z3, (byte) 2));
                if (i == this.d.participants.participants.size() - 1) {
                    z9 = false;
                }
                y5fVar.e(b2, null, null, z9);
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        uqa uqaVar = this.f;
        if (i == 20) {
            nj G = uqa.G(7, uqaVar.c1, uqaVar.u1, this.c);
            G.setLayoutParams(new wf9(-1, -1));
            return new kg9(G);
        }
        y5f y5fVar = new y5f(9, 0, uqaVar.u1, this.c, true, false);
        y5fVar.setLayoutParams(new wf9(-1, -2));
        return new kg9(y5fVar);
    }
}
