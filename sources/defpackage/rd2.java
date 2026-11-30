package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class rd2 implements Runnable {
    public final byte a;
    public final yd2 b;

    public rd2(yd2 yd2Var, byte b) {
        this.a = b;
        this.b = yd2Var;
    }

    @Override
    public final void run() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        byte b = this.a;
        yd2 yd2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = yd2Var.w;
                vd2 vd2Var = yd2Var.Y0;
                if (vd2Var != null) {
                    if (yd2Var.L) {
                        tL_chatAdminRights = yd2Var.N;
                    } else {
                        tL_chatAdminRights = null;
                    }
                    vd2Var.b(0, tL_chatAdminRights, null, yd2Var.T);
                }
                Bundle l = ks2.l("scrollToTopOnResume", true);
                l.putLong("chat_id", yd2Var.x.id);
                if (!yd2Var.getMessagesController().C(l, yd2Var, null, null)) {
                    yd2Var.o0(false);
                    return;
                }
                cv1 cv1Var = new cv1(l);
                yd2Var.presentFragment(cv1Var, true);
                if (e31.a(cv1Var)) {
                    if (yd2Var.a1) {
                        if (yd2Var.L) {
                            String str = user.first_name;
                            d21 d21Var = new d21(cv1Var.getParentActivity(), cv1Var.Ca);
                            d21Var.h(2131624049, "Shield");
                            ck9.r("UserAddedAsAdminHint", null, 2131743415, new Object[]{str}, d21Var.b);
                            w21.g(cv1Var, d21Var, 1500).j();
                            return;
                        }
                        return;
                    } else if (!yd2Var.M && yd2Var.L) {
                        e31.C(user.first_name, cv1Var).j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                yd2Var.m0(false);
                return;
            default:
                if (yd2Var.r) {
                    long j = yd2Var.n;
                    hd[] hdVarArr = {new hd(3, null, yd2Var.getParentActivity())};
                    yd2Var.getMessagesController().q5(yd2Var.s, j, true, false, true, new xh0(hdVarArr, (byte) 4), new xh0(hdVarArr, (byte) 5));
                    hdVarArr[0].q(300L);
                }
                vd2 vd2Var2 = yd2Var.Y0;
                if (vd2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = yd2Var.N;
                    if (!tL_chatAdminRights2.change_info && !tL_chatAdminRights2.post_messages && !tL_chatAdminRights2.manage_direct_messages && !tL_chatAdminRights2.manage_welcome_messages && !tL_chatAdminRights2.edit_messages && !tL_chatAdminRights2.delete_messages && !tL_chatAdminRights2.ban_users && !tL_chatAdminRights2.invite_users && ((!yd2Var.H || !tL_chatAdminRights2.manage_topics) && !tL_chatAdminRights2.pin_messages && !tL_chatAdminRights2.manage_ranks && !tL_chatAdminRights2.add_admins && !tL_chatAdminRights2.anonymous && !tL_chatAdminRights2.manage_call && ((!yd2Var.F || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories && !tL_chatAdminRights2.delete_stories)) && !tL_chatAdminRights2.other))) {
                        i = 0;
                    }
                    vd2Var2.b(i, tL_chatAdminRights2, yd2Var.P, yd2Var.T);
                    yd2Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
