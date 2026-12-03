package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class pv8 implements ef2 {
    public final TLRPC.Chat a;
    public final hf2 b;
    public final ProfileActivity c;

    public pv8(ProfileActivity profileActivity, TLRPC.Chat chat, hf2 hf2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = hf2Var;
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
            hf2 hf2Var = this.b;
            if (hf2Var.R && hf2Var.getParentLayout() != null) {
                for (e eVar : hf2Var.getParentLayout().getFragmentStack()) {
                    if (eVar instanceof yg1) {
                        yg1 yg1Var = (yg1) eVar;
                        yg1Var.Z0();
                        pl.e3(new bb8(yg1Var, X1, chat, (byte) 14));
                        return;
                    }
                }
            }
        }
    }
}
