package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class c69 implements xg2 {
    public final TLRPC.Chat a;
    public final ah2 b;
    public final ProfileActivity c;

    public c69(ProfileActivity profileActivity, TLRPC.Chat chat, ah2 ah2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = ah2Var;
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
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1));
        if (X1 != null && (chat = this.a) != null && profileActivity.h1 != 0) {
            ah2 ah2Var = this.b;
            if (ah2Var.U && ah2Var.getParentLayout() != null) {
                for (e eVar : ah2Var.getParentLayout().getFragmentStack()) {
                    if (eVar instanceof ci1) {
                        ci1 ci1Var = (ci1) eVar;
                        ci1Var.h1();
                        cm.f3(new yf8(ci1Var, X1, chat, (byte) 21));
                        return;
                    }
                }
            }
        }
    }
}
