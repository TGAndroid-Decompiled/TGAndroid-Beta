package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class pe2 implements Runnable {
    public final byte a;
    public final we2 b;

    public pe2(we2 we2Var, byte b) {
        this.a = b;
        this.b = we2Var;
    }

    @Override
    public final void run() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        byte b = this.a;
        we2 we2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = we2Var.w;
                te2 te2Var = we2Var.Y0;
                if (te2Var != null) {
                    if (we2Var.L) {
                        tL_chatAdminRights = we2Var.N;
                    } else {
                        tL_chatAdminRights = null;
                    }
                    te2Var.b(0, tL_chatAdminRights, null, we2Var.T);
                }
                Bundle l = ht2.l("scrollToTopOnResume", true);
                l.putLong("chat_id", we2Var.x.id);
                if (!we2Var.getMessagesController().C(l, we2Var, null, null)) {
                    we2Var.q0(false);
                    return;
                }
                zv1 zv1Var = new zv1(l);
                we2Var.presentFragment(zv1Var, true);
                if (d41.a(zv1Var)) {
                    if (we2Var.a1) {
                        if (we2Var.L) {
                            String str = user.first_name;
                            c31 c31Var = new c31(zv1Var.getParentActivity(), zv1Var.Ca);
                            c31Var.h(2131624049, "Shield");
                            mk9.r("UserAddedAsAdminHint", null, 2131743391, new Object[]{str}, c31Var.b);
                            v31.g(zv1Var, c31Var, 1500).j();
                            return;
                        }
                        return;
                    } else if (!we2Var.M && we2Var.L) {
                        d41.C(user.first_name, zv1Var).j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                we2Var.o0(false);
                return;
            default:
                if (we2Var.r) {
                    long j = we2Var.n;
                    ie[] ieVarArr = {new ie(3, null, we2Var.getParentActivity())};
                    we2Var.getMessagesController().r5(we2Var.s, j, true, false, true, new xi0(ieVarArr, (byte) 4), new xi0(ieVarArr, (byte) 5));
                    ieVarArr[0].q(300L);
                }
                te2 te2Var2 = we2Var.Y0;
                if (te2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = we2Var.N;
                    if (!tL_chatAdminRights2.change_info && !tL_chatAdminRights2.post_messages && !tL_chatAdminRights2.manage_direct_messages && !tL_chatAdminRights2.manage_welcome_messages && !tL_chatAdminRights2.edit_messages && !tL_chatAdminRights2.delete_messages && !tL_chatAdminRights2.ban_users && !tL_chatAdminRights2.invite_users && ((!we2Var.H || !tL_chatAdminRights2.manage_topics) && !tL_chatAdminRights2.pin_messages && !tL_chatAdminRights2.manage_ranks && !tL_chatAdminRights2.add_admins && !tL_chatAdminRights2.anonymous && !tL_chatAdminRights2.manage_call && ((!we2Var.F || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories && !tL_chatAdminRights2.delete_stories)) && !tL_chatAdminRights2.other))) {
                        i = 0;
                    }
                    te2Var2.b(i, tL_chatAdminRights2, we2Var.P, we2Var.T);
                    we2Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
