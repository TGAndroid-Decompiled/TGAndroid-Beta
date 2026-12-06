package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class ef2 implements Runnable {
    public final byte a;
    public final lf2 b;

    public ef2(lf2 lf2Var, byte b) {
        this.a = b;
        this.b = lf2Var;
    }

    @Override
    public final void run() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        byte b = this.a;
        lf2 lf2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = lf2Var.w;
                if2 if2Var = lf2Var.Y0;
                if (if2Var != null) {
                    if (lf2Var.L) {
                        tL_chatAdminRights = lf2Var.N;
                    } else {
                        tL_chatAdminRights = null;
                    }
                    if2Var.b(0, tL_chatAdminRights, null, lf2Var.T);
                }
                Bundle k = gu2.k("scrollToTopOnResume", true);
                k.putLong("chat_id", lf2Var.x.id);
                if (!lf2Var.getMessagesController().C(k, lf2Var, null, null)) {
                    lf2Var.q0(false);
                    return;
                }
                gw1 gw1Var = new gw1(k);
                lf2Var.presentFragment(gw1Var, true);
                if (h41.a(gw1Var)) {
                    if (lf2Var.a1) {
                        if (lf2Var.L) {
                            String str = user.first_name;
                            g31 g31Var = new g31(gw1Var.getParentActivity(), gw1Var.Da);
                            g31Var.h(2131624050, "Shield");
                            to9.r("UserAddedAsAdminHint", null, 2131743365, new Object[]{str}, g31Var.b);
                            z31.g(gw1Var, g31Var, 1500).j();
                            return;
                        }
                        return;
                    } else if (!lf2Var.M && lf2Var.L) {
                        h41.C(user.first_name, gw1Var).j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                lf2Var.o0(false);
                return;
            default:
                if (lf2Var.r) {
                    long j = lf2Var.n;
                    wd[] wdVarArr = {new wd(3, null, lf2Var.getParentActivity())};
                    lf2Var.getMessagesController().r5(lf2Var.s, j, true, false, true, new aj0(wdVarArr, (byte) 4), new aj0(wdVarArr, (byte) 5));
                    wdVarArr[0].t(300L);
                }
                if2 if2Var2 = lf2Var.Y0;
                if (if2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = lf2Var.N;
                    if (!tL_chatAdminRights2.change_info && !tL_chatAdminRights2.post_messages && !tL_chatAdminRights2.manage_direct_messages && !tL_chatAdminRights2.manage_welcome_messages && !tL_chatAdminRights2.edit_messages && !tL_chatAdminRights2.delete_messages && !tL_chatAdminRights2.ban_users && !tL_chatAdminRights2.invite_users && ((!lf2Var.H || !tL_chatAdminRights2.manage_topics) && !tL_chatAdminRights2.pin_messages && !tL_chatAdminRights2.manage_ranks && !tL_chatAdminRights2.add_admins && !tL_chatAdminRights2.anonymous && !tL_chatAdminRights2.manage_call && ((!lf2Var.F || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories && !tL_chatAdminRights2.delete_stories)) && !tL_chatAdminRights2.other))) {
                        i = 0;
                    }
                    if2Var2.b(i, tL_chatAdminRights2, lf2Var.P, lf2Var.T);
                    lf2Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
