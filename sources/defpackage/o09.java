package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class o09 implements jf2 {
    public final bxb a;
    public final mf2 b;
    public final ProfileActivity c;

    public o09(ProfileActivity profileActivity, bxb bxbVar, mf2 mf2Var) {
        this.c = profileActivity;
        this.a = bxbVar;
        this.b = mf2Var;
    }

    @Override
    public final void a(k2d k2dVar) {
        int i;
        ProfileActivity profileActivity = this.c;
        UndoView undoView = profileActivity.P;
        long j = -profileActivity.i1;
        if (profileActivity.I2.megagroup) {
            i = 10;
        } else {
            i = 9;
        }
        undoView.m(j, k2dVar, i);
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        bxb bxbVar;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        k2d b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
        if (b2 != null && (bxbVar = this.a) != null && profileActivity.h1 != 0) {
            mf2 mf2Var = this.b;
            if (mf2Var.U && mf2Var.getParentLayout() != null) {
                for (e eVar : mf2Var.getParentLayout().getFragmentStack()) {
                    if (eVar instanceof kh1) {
                        kh1 kh1Var = (kh1) eVar;
                        kh1Var.h1();
                        nm.h3(new s28(kh1Var, b2, bxbVar, (byte) 28));
                        return;
                    }
                }
            }
        }
    }
}
