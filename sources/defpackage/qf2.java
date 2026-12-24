package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class qf2 implements Runnable {
    public final byte a;
    public final xf2 b;

    public qf2(xf2 xf2Var, byte b) {
        this.a = b;
        this.b = xf2Var;
    }

    @Override
    public final void run() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        byte b = this.a;
        xf2 xf2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = xf2Var.w;
                uf2 uf2Var = xf2Var.Y0;
                if (uf2Var != null) {
                    if (xf2Var.L) {
                        tL_chatAdminRights = xf2Var.N;
                    } else {
                        tL_chatAdminRights = null;
                    }
                    uf2Var.b(0, tL_chatAdminRights, null, xf2Var.T);
                }
                Bundle j = xu2.j("scrollToTopOnResume", true);
                j.putLong("chat_id", xf2Var.x.id);
                if (!xf2Var.getMessagesController().C(j, xf2Var, null, null)) {
                    xf2Var.r0(false);
                    return;
                }
                zv1 zv1Var = new zv1(j);
                xf2Var.presentFragment(zv1Var, true);
                if (j41.a(zv1Var)) {
                    if (xf2Var.a1) {
                        if (xf2Var.L) {
                            String str = user.first_name;
                            i31 i31Var = new i31(zv1Var.getParentActivity(), zv1Var.Ia);
                            i31Var.h(2131624051, "Shield");
                            nu9.r("UserAddedAsAdminHint", null, 2131743245, new Object[]{str}, i31Var.b);
                            b41.g(zv1Var, i31Var, 1500).j();
                            return;
                        }
                        return;
                    } else if (!xf2Var.M && xf2Var.L) {
                        j41.C(user.first_name, zv1Var).j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                xf2Var.p0(false);
                return;
            default:
                if (xf2Var.r) {
                    long j2 = xf2Var.n;
                    de[] deVarArr = {new de(3, null, xf2Var.getParentActivity())};
                    xf2Var.getMessagesController().t5(xf2Var.s, j2, true, false, true, new gj0(deVarArr, (byte) 4), new gj0(deVarArr, (byte) 5));
                    deVarArr[0].r(300L);
                }
                uf2 uf2Var2 = xf2Var.Y0;
                if (uf2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = xf2Var.N;
                    if (!tL_chatAdminRights2.change_info && !tL_chatAdminRights2.post_messages && !tL_chatAdminRights2.manage_direct_messages && !tL_chatAdminRights2.manage_welcome_messages && !tL_chatAdminRights2.edit_messages && !tL_chatAdminRights2.delete_messages && !tL_chatAdminRights2.ban_users && !tL_chatAdminRights2.invite_users && ((!xf2Var.H || !tL_chatAdminRights2.manage_topics) && !tL_chatAdminRights2.pin_messages && !tL_chatAdminRights2.manage_ranks && !tL_chatAdminRights2.add_admins && !tL_chatAdminRights2.anonymous && !tL_chatAdminRights2.manage_call && ((!xf2Var.F || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories && !tL_chatAdminRights2.delete_stories)) && !tL_chatAdminRights2.other))) {
                        i = 0;
                    }
                    uf2Var2.b(i, tL_chatAdminRights2, xf2Var.P, xf2Var.T);
                    xf2Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
