package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class ut8 implements wd2 {
    public final TLRPC.Chat a;
    public final zd2 b;
    public final ProfileActivity c;

    public ut8(ProfileActivity profileActivity, TLRPC.Chat chat, zd2 zd2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = zd2Var;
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
            zd2 zd2Var = this.b;
            if (zd2Var.R && zd2Var.getParentLayout() != null) {
                for (e eVar : zd2Var.getParentLayout().getFragmentStack()) {
                    if (eVar instanceof yf1) {
                        yf1 yf1Var = (yf1) eVar;
                        yf1Var.Y0();
                        hl.d3(new h98(yf1Var, X1, chat, (byte) 14));
                        return;
                    }
                }
            }
        }
    }
}
