package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class tg2 implements Runnable {
    public final byte a;
    public final ah2 b;

    public tg2(ah2 ah2Var, byte b) {
        this.a = b;
        this.b = ah2Var;
    }

    @Override
    public final void run() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        byte b = this.a;
        ah2 ah2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = ah2Var.w;
                xg2 xg2Var = ah2Var.b1;
                if (xg2Var != null) {
                    if (ah2Var.O) {
                        tL_chatAdminRights = ah2Var.Q;
                    } else {
                        tL_chatAdminRights = null;
                    }
                    xg2Var.b(0, tL_chatAdminRights, null, ah2Var.W);
                }
                Bundle m = xv2.m("scrollToTopOnResume", true);
                m.putLong("chat_id", ah2Var.x.id);
                if (!ah2Var.getMessagesController().C(m, ah2Var, null, null)) {
                    ah2Var.x0(false);
                    return;
                }
                zw1 zw1Var = new zw1(m);
                ah2Var.presentFragment(zw1Var, true);
                if (d51.a(zw1Var)) {
                    if (ah2Var.d1) {
                        if (ah2Var.O) {
                            String str = user.first_name;
                            d41 d41Var = new d41(zw1Var.getParentActivity(), zw1Var.Ka);
                            d41Var.h(2131624064, "Shield");
                            le9.r("UserAddedAsAdminHint", null, 2131743290, new Object[]{str}, d41Var.b);
                            w41.g(zw1Var, d41Var, 1500).j();
                            return;
                        }
                        return;
                    } else if (!ah2Var.P && ah2Var.O) {
                        d51.C(user.first_name, zw1Var).j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                ah2Var.v0(false);
                return;
            default:
                if (ah2Var.r) {
                    long j = ah2Var.n;
                    ee[] eeVarArr = {new ee(3, null, ah2Var.getParentActivity())};
                    ah2Var.getMessagesController().r5(ah2Var.s, j, true, false, true, new sj0(eeVarArr, (byte) 4), new sj0(eeVarArr, (byte) 5));
                    eeVarArr[0].r(300L);
                }
                xg2 xg2Var2 = ah2Var.b1;
                if (xg2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = ah2Var.Q;
                    if (!tL_chatAdminRights2.change_info && !tL_chatAdminRights2.post_messages && !tL_chatAdminRights2.manage_direct_messages && !tL_chatAdminRights2.manage_welcome_messages && !tL_chatAdminRights2.edit_messages && !tL_chatAdminRights2.delete_messages && !tL_chatAdminRights2.ban_users && !tL_chatAdminRights2.invite_users && ((!ah2Var.K || !tL_chatAdminRights2.manage_topics) && !tL_chatAdminRights2.pin_messages && !tL_chatAdminRights2.manage_ranks && !tL_chatAdminRights2.add_admins && !tL_chatAdminRights2.anonymous && !tL_chatAdminRights2.manage_call && ((!ah2Var.I || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories && !tL_chatAdminRights2.delete_stories)) && !tL_chatAdminRights2.other))) {
                        i = 0;
                    }
                    xg2Var2.b(i, tL_chatAdminRights2, ah2Var.S, ah2Var.W);
                    ah2Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
