package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class o79 implements ai2 {
    public final TLRPC.Chat a;
    public final di2 b;
    public final ProfileActivity c;

    public o79(ProfileActivity profileActivity, TLRPC.Chat chat, di2 di2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = di2Var;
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
        TLRPC.User a2 = profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1));
        if (a2 != null && (chat = this.a) != null && profileActivity.h1 != 0) {
            di2 di2Var = this.b;
            if (di2Var.U && di2Var.getParentLayout() != null) {
                for (e eVar : di2Var.getParentLayout().getFragmentStack()) {
                    if (eVar instanceof aj1) {
                        aj1 aj1Var = (aj1) eVar;
                        aj1Var.h1();
                        cn.g3(new r98(aj1Var, a2, chat, (byte) 26));
                        return;
                    }
                }
            }
        }
    }
}
