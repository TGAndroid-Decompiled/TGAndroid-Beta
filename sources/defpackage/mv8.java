package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class mv8 implements zd2 {
    public final iqb a;
    public final ce2 b;
    public final ProfileActivity c;

    public mv8(ProfileActivity profileActivity, iqb iqbVar, ce2 ce2Var) {
        this.c = profileActivity;
        this.a = iqbVar;
        this.b = ce2Var;
    }

    @Override
    public final void a(s8d s8dVar) {
        int i;
        ProfileActivity profileActivity = this.c;
        UndoView undoView = profileActivity.P;
        long j = -profileActivity.i1;
        if (profileActivity.I2.megagroup) {
            i = 10;
        } else {
            i = 9;
        }
        undoView.m(j, s8dVar, i);
    }

    @Override
    public final void b(int i, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        iqb iqbVar;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        s8d b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
        if (b2 != null && (iqbVar = this.a) != null && profileActivity.h1 != 0) {
            ce2 ce2Var = this.b;
            if (ce2Var.U && ce2Var.getParentLayout() != null) {
                for (e eVar : ce2Var.getParentLayout().getFragmentStack()) {
                    if (eVar instanceof vg1) {
                        vg1 vg1Var = (vg1) eVar;
                        vg1Var.h1();
                        pm.h3(new ky7(vg1Var, b2, iqbVar, (byte) 28));
                        return;
                    }
                }
            }
        }
    }
}
