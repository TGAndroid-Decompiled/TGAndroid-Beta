package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class af2 implements Runnable {
    public final byte a;
    public final hf2 b;

    public af2(hf2 hf2Var, byte b) {
        this.a = b;
        this.b = hf2Var;
    }

    @Override
    public final void run() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        byte b = this.a;
        hf2 hf2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = hf2Var.w;
                ef2 ef2Var = hf2Var.Y0;
                if (ef2Var != null) {
                    if (hf2Var.L) {
                        tL_chatAdminRights = hf2Var.N;
                    } else {
                        tL_chatAdminRights = null;
                    }
                    ef2Var.b(0, tL_chatAdminRights, null, hf2Var.T);
                }
                Bundle k = zt2.k("scrollToTopOnResume", true);
                k.putLong("chat_id", hf2Var.x.id);
                if (!hf2Var.getMessagesController().C(k, hf2Var, null, null)) {
                    hf2Var.q0(false);
                    return;
                }
                cw1 cw1Var = new cw1(k);
                hf2Var.presentFragment(cw1Var, true);
                if (c41.a(cw1Var)) {
                    if (hf2Var.a1) {
                        if (hf2Var.L) {
                            String str = user.first_name;
                            b31 b31Var = new b31(cw1Var.getParentActivity(), cw1Var.Da);
                            b31Var.h(2131624049, "Shield");
                            ep9.q("UserAddedAsAdminHint", null, 2131743406, new Object[]{str}, b31Var.b);
                            u31.g(cw1Var, b31Var, 1500).j();
                            return;
                        }
                        return;
                    } else if (!hf2Var.M && hf2Var.L) {
                        c41.C(user.first_name, cw1Var).j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                hf2Var.o0(false);
                return;
            default:
                if (hf2Var.r) {
                    long j = hf2Var.n;
                    qd[] qdVarArr = {new qd(3, null, hf2Var.getParentActivity())};
                    hf2Var.getMessagesController().r5(hf2Var.s, j, true, false, true, new vi0(qdVarArr, (byte) 4), new vi0(qdVarArr, (byte) 5));
                    qdVarArr[0].q(300L);
                }
                ef2 ef2Var2 = hf2Var.Y0;
                if (ef2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = hf2Var.N;
                    if (!tL_chatAdminRights2.change_info && !tL_chatAdminRights2.post_messages && !tL_chatAdminRights2.manage_direct_messages && !tL_chatAdminRights2.manage_welcome_messages && !tL_chatAdminRights2.edit_messages && !tL_chatAdminRights2.delete_messages && !tL_chatAdminRights2.ban_users && !tL_chatAdminRights2.invite_users && ((!hf2Var.H || !tL_chatAdminRights2.manage_topics) && !tL_chatAdminRights2.pin_messages && !tL_chatAdminRights2.manage_ranks && !tL_chatAdminRights2.add_admins && !tL_chatAdminRights2.anonymous && !tL_chatAdminRights2.manage_call && ((!hf2Var.F || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories && !tL_chatAdminRights2.delete_stories)) && !tL_chatAdminRights2.other))) {
                        i = 0;
                    }
                    ef2Var2.b(i, tL_chatAdminRights2, hf2Var.P, hf2Var.T);
                    hf2Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
