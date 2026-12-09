package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class ly8 implements mf2 {
    public final TLRPC.Chat a;
    public final pf2 b;
    public final ProfileActivity c;

    public ly8(ProfileActivity profileActivity, TLRPC.Chat chat, pf2 pf2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = pf2Var;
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
            pf2 pf2Var = this.b;
            if (pf2Var.R && pf2Var.getParentLayout() != null) {
                for (e eVar : pf2Var.getParentLayout().getFragmentStack()) {
                    if (eVar instanceof hh1) {
                        hh1 hh1Var = (hh1) eVar;
                        hh1Var.Z0();
                        bm.f3(new wd8(hh1Var, X1, chat, (byte) 14));
                        return;
                    }
                }
            }
        }
    }
}
