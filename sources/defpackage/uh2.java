package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class uh2 implements Runnable {
    public final byte a;
    public final bi2 b;

    public uh2(bi2 bi2Var, byte b) {
        this.a = b;
        this.b = bi2Var;
    }

    @Override
    public final void run() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        byte b = this.a;
        bi2 bi2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = bi2Var.w;
                yh2 yh2Var = bi2Var.b1;
                if (yh2Var != null) {
                    if (bi2Var.O) {
                        tL_chatAdminRights = bi2Var.Q;
                    } else {
                        tL_chatAdminRights = null;
                    }
                    yh2Var.b(0, tL_chatAdminRights, null, bi2Var.W);
                }
                Bundle m = yw2.m("scrollToTopOnResume", true);
                m.putLong("chat_id", bi2Var.x.id);
                if (!bi2Var.getMessagesController().C(m, bi2Var, null, null)) {
                    bi2Var.y0(false);
                    return;
                }
                wx1 wx1Var = new wx1(m);
                bi2Var.presentFragment(wx1Var, true);
                if (b61.a(wx1Var)) {
                    if (bi2Var.d1) {
                        if (bi2Var.O) {
                            String str = user.first_name;
                            b51 b51Var = new b51(wx1Var.getParentActivity(), wx1Var.Ma);
                            b51Var.h(2131624065, "Shield");
                            hd9.q("UserAddedAsAdminHint", null, 2131743217, new Object[]{str}, b51Var.b);
                            u51.g(wx1Var, b51Var, 1500).j();
                            return;
                        }
                        return;
                    } else if (!bi2Var.P && bi2Var.O) {
                        b61.C(user.first_name, wx1Var).j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                bi2Var.w0(false);
                return;
            default:
                if (bi2Var.r) {
                    long j = bi2Var.n;
                    ef[] efVarArr = {new ef(3, null, bi2Var.getParentActivity())};
                    bi2Var.getMessagesController().w5(bi2Var.s, j, true, false, true, new sk0(efVarArr, (byte) 4), new sk0(efVarArr, (byte) 5));
                    efVarArr[0].r(300L);
                }
                yh2 yh2Var2 = bi2Var.b1;
                if (yh2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = bi2Var.Q;
                    if (!tL_chatAdminRights2.change_info && !tL_chatAdminRights2.post_messages && !tL_chatAdminRights2.manage_direct_messages && !tL_chatAdminRights2.manage_welcome_messages && !tL_chatAdminRights2.edit_messages && !tL_chatAdminRights2.delete_messages && !tL_chatAdminRights2.ban_users && !tL_chatAdminRights2.invite_users && ((!bi2Var.K || !tL_chatAdminRights2.manage_topics) && !tL_chatAdminRights2.pin_messages && !tL_chatAdminRights2.manage_ranks && !tL_chatAdminRights2.add_admins && !tL_chatAdminRights2.anonymous && !tL_chatAdminRights2.manage_call && ((!bi2Var.I || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories && !tL_chatAdminRights2.delete_stories)) && !tL_chatAdminRights2.other))) {
                        i = 0;
                    }
                    yh2Var2.b(i, tL_chatAdminRights2, bi2Var.S, bi2Var.W);
                    bi2Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
