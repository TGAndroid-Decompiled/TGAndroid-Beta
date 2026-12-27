package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class nh2 implements Runnable {
    public final byte a;
    public final uh2 b;

    public nh2(uh2 uh2Var, byte b) {
        this.a = b;
        this.b = uh2Var;
    }

    @Override
    public final void run() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        byte b = this.a;
        uh2 uh2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = uh2Var.w;
                rh2 rh2Var = uh2Var.b1;
                if (rh2Var != null) {
                    if (uh2Var.O) {
                        tL_chatAdminRights = uh2Var.Q;
                    } else {
                        tL_chatAdminRights = null;
                    }
                    rh2Var.b(0, tL_chatAdminRights, null, uh2Var.W);
                }
                Bundle m = sw2.m("scrollToTopOnResume", true);
                m.putLong("chat_id", uh2Var.x.id);
                if (!uh2Var.getMessagesController().C(m, uh2Var, null, null)) {
                    uh2Var.y0(false);
                    return;
                }
                rx1 rx1Var = new rx1(m);
                uh2Var.presentFragment(rx1Var, true);
                if (x51.a(rx1Var)) {
                    if (uh2Var.d1) {
                        if (uh2Var.O) {
                            String str = user.first_name;
                            x41 x41Var = new x41(rx1Var.getParentActivity(), rx1Var.Na);
                            x41Var.h(2131624065, "Shield");
                            de9.q("UserAddedAsAdminHint", null, 2131743217, new Object[]{str}, x41Var.b);
                            q51.g(rx1Var, x41Var, 1500).j();
                            return;
                        }
                        return;
                    } else if (!uh2Var.P && uh2Var.O) {
                        x51.C(user.first_name, rx1Var).j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                uh2Var.w0(false);
                return;
            default:
                if (uh2Var.r) {
                    long j = uh2Var.n;
                    df[] dfVarArr = {new df(3, null, uh2Var.getParentActivity())};
                    uh2Var.getMessagesController().x5(uh2Var.s, j, true, false, true, new pk0(dfVarArr, (byte) 4), new pk0(dfVarArr, (byte) 5));
                    dfVarArr[0].r(300L);
                }
                rh2 rh2Var2 = uh2Var.b1;
                if (rh2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = uh2Var.Q;
                    if (!tL_chatAdminRights2.change_info && !tL_chatAdminRights2.post_messages && !tL_chatAdminRights2.manage_direct_messages && !tL_chatAdminRights2.manage_welcome_messages && !tL_chatAdminRights2.edit_messages && !tL_chatAdminRights2.delete_messages && !tL_chatAdminRights2.ban_users && !tL_chatAdminRights2.invite_users && ((!uh2Var.K || !tL_chatAdminRights2.manage_topics) && !tL_chatAdminRights2.pin_messages && !tL_chatAdminRights2.manage_ranks && !tL_chatAdminRights2.add_admins && !tL_chatAdminRights2.anonymous && !tL_chatAdminRights2.manage_call && ((!uh2Var.I || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories && !tL_chatAdminRights2.delete_stories)) && !tL_chatAdminRights2.other))) {
                        i = 0;
                    }
                    rh2Var2.b(i, tL_chatAdminRights2, uh2Var.S, uh2Var.W);
                    uh2Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
