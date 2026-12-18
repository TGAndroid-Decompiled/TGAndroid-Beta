package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.UserInfoActivity;
public final class buc implements yvc {
    public final byte a;
    public final UserInfoActivity b;

    public buc(UserInfoActivity userInfoActivity, byte b) {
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
                    zaVar.k3.O(true);
                }
                userInfoActivity.m0(true);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (userInfoActivity.O != chat) {
                    userInfoActivity.O = chat;
                    if (chat != null) {
                        xv2.v(null, 2131751192, d51.b0(userInfoActivity), 2131623990, 36);
                    }
                    userInfoActivity.m0(true);
                    za zaVar2 = userInfoActivity.y;
                    if (zaVar2 != null) {
                        zaVar2.k3.O(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
