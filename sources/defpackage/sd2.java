package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class sd2 implements Runnable {
    public final byte a;
    public final zd2 b;

    public sd2(zd2 zd2Var, byte b) {
        this.a = b;
        this.b = zd2Var;
    }

    @Override
    public final void run() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        byte b = this.a;
        zd2 zd2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = zd2Var.w;
                wd2 wd2Var = zd2Var.Y0;
                if (wd2Var != null) {
                    if (zd2Var.L) {
                        tL_chatAdminRights = zd2Var.N;
                    } else {
                        tL_chatAdminRights = null;
                    }
                    wd2Var.b(0, tL_chatAdminRights, null, zd2Var.T);
                }
                Bundle l = ls2.l("scrollToTopOnResume", true);
                l.putLong("chat_id", zd2Var.x.id);
                if (!zd2Var.getMessagesController().C(l, zd2Var, null, null)) {
                    zd2Var.p0(false);
                    return;
                }
                cv1 cv1Var = new cv1(l);
                zd2Var.presentFragment(cv1Var, true);
                if (e31.a(cv1Var)) {
                    if (zd2Var.a1) {
                        if (zd2Var.L) {
                            String str = user.first_name;
                            d21 d21Var = new d21(cv1Var.getParentActivity(), cv1Var.Da);
                            d21Var.h(2131624049, "Shield");
                            jl9.q("UserAddedAsAdminHint", null, 2131743415, new Object[]{str}, d21Var.b);
                            w21.g(cv1Var, d21Var, 1500).j();
                            return;
                        }
                        return;
                    } else if (!zd2Var.M && zd2Var.L) {
                        e31.C(user.first_name, cv1Var).j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                zd2Var.n0(false);
                return;
            default:
                if (zd2Var.r) {
                    long j = zd2Var.n;
                    id[] idVarArr = {new id(3, null, zd2Var.getParentActivity())};
                    zd2Var.getMessagesController().q5(zd2Var.s, j, true, false, true, new xh0(idVarArr, (byte) 4), new xh0(idVarArr, (byte) 5));
                    idVarArr[0].q(300L);
                }
                wd2 wd2Var2 = zd2Var.Y0;
                if (wd2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = zd2Var.N;
                    if (!tL_chatAdminRights2.change_info && !tL_chatAdminRights2.post_messages && !tL_chatAdminRights2.manage_direct_messages && !tL_chatAdminRights2.manage_welcome_messages && !tL_chatAdminRights2.edit_messages && !tL_chatAdminRights2.delete_messages && !tL_chatAdminRights2.ban_users && !tL_chatAdminRights2.invite_users && ((!zd2Var.H || !tL_chatAdminRights2.manage_topics) && !tL_chatAdminRights2.pin_messages && !tL_chatAdminRights2.manage_ranks && !tL_chatAdminRights2.add_admins && !tL_chatAdminRights2.anonymous && !tL_chatAdminRights2.manage_call && ((!zd2Var.F || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories && !tL_chatAdminRights2.delete_stories)) && !tL_chatAdminRights2.other))) {
                        i = 0;
                    }
                    wd2Var2.b(i, tL_chatAdminRights2, zd2Var.P, zd2Var.T);
                    zd2Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
