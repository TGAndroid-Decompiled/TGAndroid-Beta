package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class hf2 implements Runnable {
    public final byte a;
    public final of2 b;

    public hf2(of2 of2Var, byte b) {
        this.a = b;
        this.b = of2Var;
    }

    @Override
    public final void run() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        byte b = this.a;
        of2 of2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = of2Var.w;
                lf2 lf2Var = of2Var.Y0;
                if (lf2Var != null) {
                    if (of2Var.L) {
                        tL_chatAdminRights = of2Var.N;
                    } else {
                        tL_chatAdminRights = null;
                    }
                    lf2Var.b(0, tL_chatAdminRights, null, of2Var.T);
                }
                Bundle k = ku2.k("scrollToTopOnResume", true);
                k.putLong("chat_id", of2Var.x.id);
                if (!of2Var.getMessagesController().C(k, of2Var, null, null)) {
                    of2Var.r0(false);
                    return;
                }
                hw1 hw1Var = new hw1(k);
                of2Var.presentFragment(hw1Var, true);
                if (m41.a(hw1Var)) {
                    if (of2Var.a1) {
                        if (of2Var.L) {
                            String str = user.first_name;
                            l31 l31Var = new l31(hw1Var.getParentActivity(), hw1Var.Ha);
                            l31Var.h(2131624050, "Shield");
                            gp9.r("UserAddedAsAdminHint", null, 2131743342, new Object[]{str}, l31Var.b);
                            e41.g(hw1Var, l31Var, 1500).j();
                            return;
                        }
                        return;
                    } else if (!of2Var.M && of2Var.L) {
                        m41.C(user.first_name, hw1Var).j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                of2Var.p0(false);
                return;
            default:
                if (of2Var.r) {
                    long j = of2Var.n;
                    ce[] ceVarArr = {new ce(3, null, of2Var.getParentActivity())};
                    of2Var.getMessagesController().r5(of2Var.s, j, true, false, true, new gj0(ceVarArr, (byte) 4), new gj0(ceVarArr, (byte) 5));
                    ceVarArr[0].r(300L);
                }
                lf2 lf2Var2 = of2Var.Y0;
                if (lf2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = of2Var.N;
                    if (!tL_chatAdminRights2.change_info && !tL_chatAdminRights2.post_messages && !tL_chatAdminRights2.manage_direct_messages && !tL_chatAdminRights2.manage_welcome_messages && !tL_chatAdminRights2.edit_messages && !tL_chatAdminRights2.delete_messages && !tL_chatAdminRights2.ban_users && !tL_chatAdminRights2.invite_users && ((!of2Var.H || !tL_chatAdminRights2.manage_topics) && !tL_chatAdminRights2.pin_messages && !tL_chatAdminRights2.manage_ranks && !tL_chatAdminRights2.add_admins && !tL_chatAdminRights2.anonymous && !tL_chatAdminRights2.manage_call && ((!of2Var.F || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories && !tL_chatAdminRights2.delete_stories)) && !tL_chatAdminRights2.other))) {
                        i = 0;
                    }
                    lf2Var2.b(i, tL_chatAdminRights2, of2Var.P, of2Var.T);
                    of2Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
