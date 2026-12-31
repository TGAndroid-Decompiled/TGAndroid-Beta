package defpackage;

import android.os.Bundle;
public final class vd2 implements Runnable {
    public final byte a;
    public final ce2 b;

    public vd2(ce2 ce2Var, byte b) {
        this.a = b;
        this.b = ce2Var;
    }

    @Override
    public final void run() {
        jqb jqbVar;
        byte b = this.a;
        ce2 ce2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                s8d s8dVar = ce2Var.w;
                zd2 zd2Var = ce2Var.b1;
                if (zd2Var != null) {
                    if (ce2Var.O) {
                        jqbVar = ce2Var.Q;
                    } else {
                        jqbVar = null;
                    }
                    zd2Var.b(0, jqbVar, null, ce2Var.W);
                }
                Bundle m = os2.m("scrollToTopOnResume", true);
                m.putLong("chat_id", ce2Var.x.id);
                if (!ce2Var.getMessagesController().C(m, ce2Var, null, null)) {
                    ce2Var.x0(false);
                    return;
                }
                wu1 wu1Var = new wu1(m);
                ce2Var.presentFragment(wu1Var, true);
                if (j41.a(wu1Var)) {
                    if (ce2Var.d1) {
                        if (ce2Var.O) {
                            String str = s8dVar.first_name;
                            j31 j31Var = new j31(wu1Var.getParentActivity(), wu1Var.Na);
                            j31Var.h(2131624065, "Shield");
                            dd8.p("UserAddedAsAdminHint", null, 2131743181, new Object[]{str}, j31Var.b);
                            c41.g(wu1Var, j31Var, 1500).j();
                            return;
                        }
                        return;
                    } else if (!ce2Var.P && ce2Var.O) {
                        j41.C(s8dVar.first_name, wu1Var).j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                ce2Var.v0(false);
                return;
            default:
                if (ce2Var.r) {
                    long j = ce2Var.n;
                    bf[] bfVarArr = {new bf(3, null, ce2Var.getParentActivity())};
                    ce2Var.getMessagesController().v5(ce2Var.s, j, true, false, true, new qj0(bfVarArr, (byte) 4), new qj0(bfVarArr, (byte) 5));
                    bfVarArr[0].r(300L);
                }
                zd2 zd2Var2 = ce2Var.b1;
                if (zd2Var2 != null) {
                    jqb jqbVar2 = ce2Var.Q;
                    if (!jqbVar2.change_info && !jqbVar2.post_messages && !jqbVar2.manage_direct_messages && !jqbVar2.manage_welcome_messages && !jqbVar2.edit_messages && !jqbVar2.delete_messages && !jqbVar2.ban_users && !jqbVar2.invite_users && ((!ce2Var.K || !jqbVar2.manage_topics) && !jqbVar2.pin_messages && !jqbVar2.manage_ranks && !jqbVar2.add_admins && !jqbVar2.anonymous && !jqbVar2.manage_call && ((!ce2Var.I || (!jqbVar2.post_stories && !jqbVar2.edit_stories && !jqbVar2.delete_stories)) && !jqbVar2.other))) {
                        i = 0;
                    }
                    zd2Var2.b(i, jqbVar2, ce2Var.S, ce2Var.W);
                    ce2Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
