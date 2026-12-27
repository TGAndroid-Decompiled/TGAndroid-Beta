package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.UserInfoActivity;
public final class ofe implements qhe {
    public final byte a;
    public final UserInfoActivity b;

    public ofe(UserInfoActivity userInfoActivity, byte b) {
        this.a = b;
        this.b = userInfoActivity;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        UserInfoActivity userInfoActivity = this.b;
        switch (b) {
            case 0:
                userInfoActivity.N = (TL_account.TL_birthday) obj;
                za zaVar = userInfoActivity.y;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
                userInfoActivity.n0(true);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (userInfoActivity.O != chat) {
                    userInfoActivity.O = chat;
                    if (chat != null) {
                        sw2.v(null, 2131751156, x51.b0(userInfoActivity), 2131623990, 36);
                    }
                    userInfoActivity.n0(true);
                    za zaVar2 = userInfoActivity.y;
                    if (zaVar2 != null) {
                        zaVar2.j3.O(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
