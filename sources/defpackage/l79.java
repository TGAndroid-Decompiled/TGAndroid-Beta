package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class l79 implements rh2 {
    public final TLRPC.Chat a;
    public final uh2 b;
    public final ProfileActivity c;

    public l79(ProfileActivity profileActivity, TLRPC.Chat chat, uh2 uh2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = uh2Var;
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
            uh2 uh2Var = this.b;
            if (uh2Var.U && uh2Var.getParentLayout() != null) {
                for (e eVar : uh2Var.getParentLayout().getFragmentStack()) {
                    if (eVar instanceof ui1) {
                        ui1 ui1Var = (ui1) eVar;
                        ui1Var.h1();
                        an.h3(new m98(ui1Var, b2, chat, (byte) 26));
                        return;
                    }
                }
            }
        }
    }
}
