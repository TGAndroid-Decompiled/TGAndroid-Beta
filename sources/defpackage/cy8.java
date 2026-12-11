package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class cy8 implements lf2 {
    public final TLRPC.Chat a;
    public final of2 b;
    public final ProfileActivity c;

    public cy8(ProfileActivity profileActivity, TLRPC.Chat chat, of2 of2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = of2Var;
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
            of2 of2Var = this.b;
            if (of2Var.R && of2Var.getParentLayout() != null) {
                for (e eVar : of2Var.getParentLayout().getFragmentStack()) {
                    if (eVar instanceof fh1) {
                        fh1 fh1Var = (fh1) eVar;
                        fh1Var.a1();
                        am.f3(new p98(fh1Var, X1, chat, (byte) 16));
                        return;
                    }
                }
            }
        }
    }
}
