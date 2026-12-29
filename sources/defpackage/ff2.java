package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class ff2 implements Runnable {
    public final byte a;
    public final mf2 b;

    public ff2(mf2 mf2Var, byte b) {
        this.a = b;
        this.b = mf2Var;
    }

    @Override
    public final void run() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        byte b = this.a;
        mf2 mf2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                k2d k2dVar = mf2Var.w;
                jf2 jf2Var = mf2Var.b1;
                if (jf2Var != null) {
                    if (mf2Var.O) {
                        tL_chatAdminRights = mf2Var.Q;
                    } else {
                        tL_chatAdminRights = null;
                    }
                    jf2Var.b(0, tL_chatAdminRights, null, mf2Var.W);
                }
                Bundle m = eu2.m("scrollToTopOnResume", true);
                m.putLong("chat_id", mf2Var.x.id);
                if (!mf2Var.getMessagesController().C(m, mf2Var, null, null)) {
                    mf2Var.y0(false);
                    return;
                }
                yv1 yv1Var = new yv1(m);
                mf2Var.presentFragment(yv1Var, true);
                if (v41.a(yv1Var)) {
                    if (mf2Var.d1) {
                        if (mf2Var.O) {
                            String str = k2dVar.first_name;
                            v31 v31Var = new v31(yv1Var.getParentActivity(), yv1Var.Na);
                            v31Var.h(2131624065, "Shield");
                            y69.q("UserAddedAsAdminHint", null, 2131743183, new Object[]{str}, v31Var.b);
                            o41.g(yv1Var, v31Var, 1500).j();
                            return;
                        }
                        return;
                    } else if (!mf2Var.P && mf2Var.O) {
                        v41.C(k2dVar.first_name, yv1Var).j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                mf2Var.w0(false);
                return;
            default:
                if (mf2Var.r) {
                    long j = mf2Var.n;
                    ze[] zeVarArr = {new ze(3, null, mf2Var.getParentActivity())};
                    mf2Var.getMessagesController().v5(mf2Var.s, j, true, false, true, new wj0(zeVarArr, (byte) 4), new wj0(zeVarArr, (byte) 5));
                    zeVarArr[0].r(300L);
                }
                jf2 jf2Var2 = mf2Var.b1;
                if (jf2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = mf2Var.Q;
                    if (!tL_chatAdminRights2.change_info && !tL_chatAdminRights2.post_messages && !tL_chatAdminRights2.manage_direct_messages && !tL_chatAdminRights2.manage_welcome_messages && !tL_chatAdminRights2.edit_messages && !tL_chatAdminRights2.delete_messages && !tL_chatAdminRights2.ban_users && !tL_chatAdminRights2.invite_users && ((!mf2Var.K || !tL_chatAdminRights2.manage_topics) && !tL_chatAdminRights2.pin_messages && !tL_chatAdminRights2.manage_ranks && !tL_chatAdminRights2.add_admins && !tL_chatAdminRights2.anonymous && !tL_chatAdminRights2.manage_call && ((!mf2Var.I || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories && !tL_chatAdminRights2.delete_stories)) && !tL_chatAdminRights2.other))) {
                        i = 0;
                    }
                    jf2Var2.b(i, tL_chatAdminRights2, mf2Var.S, mf2Var.W);
                    mf2Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
