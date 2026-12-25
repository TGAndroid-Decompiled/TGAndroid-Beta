package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class q69 implements yh2 {
    public final TLRPC.Chat a;
    public final bi2 b;
    public final ProfileActivity c;

    public q69(ProfileActivity profileActivity, TLRPC.Chat chat, bi2 bi2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = bi2Var;
    }

    @Override
    public final void a(TLRPC.User user) {
        int i;
        ProfileActivity profileActivity = this.c;
        UndoView undoView = profileActivity.P;
        long j = -profileActivity.i1;
        if (profileActivity.I2.megagroup) {
            i = 10;
        } else {
            i = 9;
        }
        undoView.m(j, user, i);
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        TLRPC.User b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
        if (b2 != null && (chat = this.a) != null && profileActivity.h1 != 0) {
            bi2 bi2Var = this.b;
            if (bi2Var.U && bi2Var.getParentLayout() != null) {
                for (e eVar : bi2Var.getParentLayout().getFragmentStack()) {
                    if (eVar instanceof yi1) {
                        yi1 yi1Var = (yi1) eVar;
                        yi1Var.h1();
                        cn.g3(new m98(yi1Var, b2, chat, (byte) 25));
                        return;
                    }
                }
            }
        }
    }
}
