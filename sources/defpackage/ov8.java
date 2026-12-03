package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class ov8 implements df2 {
    public final TLRPC.Chat a;
    public final gf2 b;
    public final ProfileActivity c;

    public ov8(ProfileActivity profileActivity, TLRPC.Chat chat, gf2 gf2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = gf2Var;
    }

    @Override
    public final void a(TLRPC.User user) {
        int i;
        ProfileActivity profileActivity = this.c;
        UndoView undoView = profileActivity.M;
        long j = -profileActivity.f1;
        if (profileActivity.F2.megagroup) {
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
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
        if (X1 != null && (chat = this.a) != null && profileActivity.e1 != 0) {
            gf2 gf2Var = this.b;
            if (gf2Var.R && gf2Var.getParentLayout() != null) {
                for (e eVar : gf2Var.getParentLayout().getFragmentStack()) {
                    if (eVar instanceof xg1) {
                        xg1 xg1Var = (xg1) eVar;
                        xg1Var.Z0();
                        ol.d3(new ab8(xg1Var, X1, chat, (byte) 14));
                        return;
                    }
                }
            }
        }
    }
}
