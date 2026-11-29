package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class vs8 implements te2 {
    public final TLRPC.Chat a;
    public final we2 b;
    public final ProfileActivity c;

    public vs8(ProfileActivity profileActivity, TLRPC.Chat chat, we2 we2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = we2Var;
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
        TLRPC.User Y1 = profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1));
        if (Y1 != null && (chat = this.a) != null && profileActivity.e1 != 0) {
            we2 we2Var = this.b;
            if (we2Var.R && we2Var.getParentLayout() != null) {
                for (e eVar : we2Var.getParentLayout().getFragmentStack()) {
                    if (eVar instanceof wg1) {
                        wg1 wg1Var = (wg1) eVar;
                        wg1Var.Z0();
                        hm.c3(new bd8(wg1Var, Y1, chat, (byte) 9));
                        return;
                    }
                }
            }
        }
    }
}
