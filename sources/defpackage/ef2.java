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
                qzc qzcVar = lf2Var.w;
                if2 if2Var = lf2Var.b1;
                if (if2Var != null) {
                    if (lf2Var.O) {
                        tL_chatAdminRights = lf2Var.Q;
                    } else {
                        tL_chatAdminRights = null;
                    }
                    if2Var.b(0, tL_chatAdminRights, null, lf2Var.W);
                }
                Bundle m = du2.m("scrollToTopOnResume", true);
                m.putLong("chat_id", lf2Var.x.id);
                if (!lf2Var.getMessagesController().C(m, lf2Var, null, null)) {
                    lf2Var.y0(false);
                    return;
                }
                yv1 yv1Var = new yv1(m);
                lf2Var.presentFragment(yv1Var, true);
                if (u41.a(yv1Var)) {
                    if (lf2Var.d1) {
                        if (lf2Var.O) {
                            String str = qzcVar.first_name;
                            u31 u31Var = new u31(yv1Var.getParentActivity(), yv1Var.Na);
                            u31Var.h(2131624065, "Shield");
                            g59.q("UserAddedAsAdminHint", null, 2131743217, new Object[]{str}, u31Var.b);
                            n41.g(yv1Var, u31Var, 1500).j();
                            return;
                        }
                        return;
                    } else if (!lf2Var.P && lf2Var.O) {
                        u41.C(qzcVar.first_name, yv1Var).j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                lf2Var.w0(false);
                return;
            default:
                if (lf2Var.r) {
                    long j = lf2Var.n;
                    ze[] zeVarArr = {new ze(3, null, lf2Var.getParentActivity())};
                    lf2Var.getMessagesController().x5(lf2Var.s, j, true, false, true, new wj0(zeVarArr, (byte) 4), new wj0(zeVarArr, (byte) 5));
                    zeVarArr[0].r(300L);
                }
                if2 if2Var2 = lf2Var.b1;
                if (if2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = lf2Var.Q;
                    if (!tL_chatAdminRights2.change_info && !tL_chatAdminRights2.post_messages && !tL_chatAdminRights2.manage_direct_messages && !tL_chatAdminRights2.manage_welcome_messages && !tL_chatAdminRights2.edit_messages && !tL_chatAdminRights2.delete_messages && !tL_chatAdminRights2.ban_users && !tL_chatAdminRights2.invite_users && ((!lf2Var.K || !tL_chatAdminRights2.manage_topics) && !tL_chatAdminRights2.pin_messages && !tL_chatAdminRights2.manage_ranks && !tL_chatAdminRights2.add_admins && !tL_chatAdminRights2.anonymous && !tL_chatAdminRights2.manage_call && ((!lf2Var.I || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories && !tL_chatAdminRights2.delete_stories)) && !tL_chatAdminRights2.other))) {
                        i = 0;
                    }
                    if2Var2.b(i, tL_chatAdminRights2, lf2Var.S, lf2Var.W);
                    lf2Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
