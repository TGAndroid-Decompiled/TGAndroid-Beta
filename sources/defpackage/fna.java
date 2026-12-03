package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fna extends kc9 {
    public final Context c;
    public TLRPC.ChatFull d;
    public ArrayList e;
    public final toa f;

    public fna(toa toaVar, Context context) {
        this.f = toaVar;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override
    public final int b() {
        TLRPC.ChatFull chatFull = this.d;
        if (chatFull != null && chatFull.participants.participants.isEmpty()) {
            return 1;
        }
        TLRPC.ChatFull chatFull2 = this.d;
        if (chatFull2 != null) {
            return chatFull2.participants.participants.size();
        }
        return 0;
    }

    @Override
    public final int d(int i) {
        TLRPC.ChatFull chatFull = this.d;
        if (chatFull != null && chatFull.participants.participants.isEmpty()) {
            return 20;
        }
        return 21;
    }

    @Override
    public final void t(od9 od9Var, int i) {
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
        toa toaVar = this.f;
        e eVar = toaVar.y1;
        View view = od9Var.a;
        if (view instanceof ugc) {
            ugc ugcVar = (ugc) view;
            boolean isEmpty = this.e.isEmpty();
            TLRPC.ChatFull chatFull = this.d;
            if (!isEmpty) {
                chatParticipant = chatFull.participants.participants.get(((Integer) this.e.get(i)).intValue());
            } else {
                chatParticipant = chatFull.participants.participants.get(i);
            }
            if (chatParticipant != null) {
                boolean z9 = true;
                if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                    TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                    String str2 = channelParticipant.rank;
                    if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = of6.M0(2131752389, "ChannelCreator");
                        }
                        z7 = true;
                        z8 = true;
                        z6 = false;
                    } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = of6.M0(2131752487, "ChannelAdmin");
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
                            str3 = of6.M0(2131752389, "ChannelCreator");
                        }
                        str = str3;
                        z = true;
                        z2 = true;
                        z3 = false;
                    } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        if (TextUtils.isEmpty(str3)) {
                            str3 = of6.M0(2131752487, "ChannelAdmin");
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
                TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                if (lhc.D(X1) && ne2.h(eVar.getMessagesController().M0(Long.valueOf(-toaVar.m1)))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                ugcVar.a(str, z, z2, z5, new lw5(this, X1, str, z, z2, z3, (byte) 2));
                if (i == this.d.participants.participants.size() - 1) {
                    z9 = false;
                }
                ugcVar.d(X1, null, null, z9);
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        toa toaVar = this.f;
        if (i == 20) {
            ji G = toa.G(7, toaVar.m1, toaVar.I1, this.c);
            G.setLayoutParams(new ad9(-1, -1));
            return new od9(G);
        }
        ugc ugcVar = new ugc(9, 0, toaVar.I1, this.c, true, false);
        ugcVar.setLayoutParams(new ad9(-1, -2));
        return new od9(ugcVar);
    }
}
