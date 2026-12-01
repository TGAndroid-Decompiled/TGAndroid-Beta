package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class me2 implements Runnable {
    public final byte a;
    public final te2 b;

    public me2(te2 te2Var, byte b) {
        this.a = b;
        this.b = te2Var;
    }

    @Override
    public final void run() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        byte b = this.a;
        te2 te2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = te2Var.w;
                qe2 qe2Var = te2Var.Y0;
                if (qe2Var != null) {
                    if (te2Var.L) {
                        tL_chatAdminRights = te2Var.N;
                    } else {
                        tL_chatAdminRights = null;
                    }
                    qe2Var.b(0, tL_chatAdminRights, null, te2Var.T);
                }
                Bundle l = et2.l("scrollToTopOnResume", true);
                l.putLong("chat_id", te2Var.x.id);
                if (!te2Var.getMessagesController().C(l, te2Var, null, null)) {
                    te2Var.p0(false);
                    return;
                }
                ov1 ov1Var = new ov1(l);
                te2Var.presentFragment(ov1Var, true);
                if (p31.a(ov1Var)) {
                    if (te2Var.a1) {
                        if (te2Var.L) {
                            String str = user.first_name;
                            o21 o21Var = new o21(ov1Var.getParentActivity(), ov1Var.Da);
                            o21Var.h(2131624049, "Shield");
                            jm9.q("UserAddedAsAdminHint", null, 2131743415, new Object[]{str}, o21Var.b);
                            h31.g(ov1Var, o21Var, 1500).j();
                            return;
                        }
                        return;
                    } else if (!te2Var.M && te2Var.L) {
                        p31.C(user.first_name, ov1Var).j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                te2Var.n0(false);
                return;
            default:
                if (te2Var.r) {
                    long j = te2Var.n;
                    hd[] hdVarArr = {new hd(3, null, te2Var.getParentActivity())};
                    te2Var.getMessagesController().q5(te2Var.s, j, true, false, true, new hi0(hdVarArr, (byte) 4), new hi0(hdVarArr, (byte) 5));
                    hdVarArr[0].q(300L);
                }
                qe2 qe2Var2 = te2Var.Y0;
                if (qe2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = te2Var.N;
                    if (!tL_chatAdminRights2.change_info && !tL_chatAdminRights2.post_messages && !tL_chatAdminRights2.manage_direct_messages && !tL_chatAdminRights2.manage_welcome_messages && !tL_chatAdminRights2.edit_messages && !tL_chatAdminRights2.delete_messages && !tL_chatAdminRights2.ban_users && !tL_chatAdminRights2.invite_users && ((!te2Var.H || !tL_chatAdminRights2.manage_topics) && !tL_chatAdminRights2.pin_messages && !tL_chatAdminRights2.manage_ranks && !tL_chatAdminRights2.add_admins && !tL_chatAdminRights2.anonymous && !tL_chatAdminRights2.manage_call && ((!te2Var.F || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories && !tL_chatAdminRights2.delete_stories)) && !tL_chatAdminRights2.other))) {
                        i = 0;
                    }
                    qe2Var2.b(i, tL_chatAdminRights2, te2Var.P, te2Var.T);
                    te2Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
