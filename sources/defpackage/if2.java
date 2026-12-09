package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class if2 implements Runnable {
    public final byte a;
    public final pf2 b;

    public if2(pf2 pf2Var, byte b) {
        this.a = b;
        this.b = pf2Var;
    }

    @Override
    public final void run() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        byte b = this.a;
        pf2 pf2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = pf2Var.w;
                mf2 mf2Var = pf2Var.Y0;
                if (mf2Var != null) {
                    if (pf2Var.L) {
                        tL_chatAdminRights = pf2Var.N;
                    } else {
                        tL_chatAdminRights = null;
                    }
                    mf2Var.b(0, tL_chatAdminRights, null, pf2Var.T);
                }
                Bundle k = lu2.k("scrollToTopOnResume", true);
                k.putLong("chat_id", pf2Var.x.id);
                if (!pf2Var.getMessagesController().C(k, pf2Var, null, null)) {
                    pf2Var.q0(false);
                    return;
                }
                kw1 kw1Var = new kw1(k);
                pf2Var.presentFragment(kw1Var, true);
                if (m41.a(kw1Var)) {
                    if (pf2Var.a1) {
                        if (pf2Var.L) {
                            String str = user.first_name;
                            l31 l31Var = new l31(kw1Var.getParentActivity(), kw1Var.Da);
                            l31Var.h(2131624050, "Shield");
                            op9.r("UserAddedAsAdminHint", null, 2131743356, new Object[]{str}, l31Var.b);
                            e41.g(kw1Var, l31Var, 1500).j();
                            return;
                        }
                        return;
                    } else if (!pf2Var.M && pf2Var.L) {
                        m41.C(user.first_name, kw1Var).j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                pf2Var.o0(false);
                return;
            default:
                if (pf2Var.r) {
                    long j = pf2Var.n;
                    de[] deVarArr = {new de(3, null, pf2Var.getParentActivity())};
                    pf2Var.getMessagesController().r5(pf2Var.s, j, true, false, true, new fj0(deVarArr, (byte) 4), new fj0(deVarArr, (byte) 5));
                    deVarArr[0].r(300L);
                }
                mf2 mf2Var2 = pf2Var.Y0;
                if (mf2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = pf2Var.N;
                    if (!tL_chatAdminRights2.change_info && !tL_chatAdminRights2.post_messages && !tL_chatAdminRights2.manage_direct_messages && !tL_chatAdminRights2.manage_welcome_messages && !tL_chatAdminRights2.edit_messages && !tL_chatAdminRights2.delete_messages && !tL_chatAdminRights2.ban_users && !tL_chatAdminRights2.invite_users && ((!pf2Var.H || !tL_chatAdminRights2.manage_topics) && !tL_chatAdminRights2.pin_messages && !tL_chatAdminRights2.manage_ranks && !tL_chatAdminRights2.add_admins && !tL_chatAdminRights2.anonymous && !tL_chatAdminRights2.manage_call && ((!pf2Var.F || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories && !tL_chatAdminRights2.delete_stories)) && !tL_chatAdminRights2.other))) {
                        i = 0;
                    }
                    mf2Var2.b(i, tL_chatAdminRights2, pf2Var.P, pf2Var.T);
                    pf2Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
