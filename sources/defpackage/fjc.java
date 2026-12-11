package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.UserInfoActivity;
public final class fjc implements xkc {
    public final byte a;
    public final UserInfoActivity b;

    public fjc(UserInfoActivity userInfoActivity, byte b) {
        this.a = b;
        this.b = userInfoActivity;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        UserInfoActivity userInfoActivity = this.b;
        switch (b) {
            case 0:
                userInfoActivity.K = (TL_account.TL_birthday) obj;
                ya yaVar = userInfoActivity.y;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                }
                userInfoActivity.g0(true);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (userInfoActivity.L != chat) {
                    userInfoActivity.L = chat;
                    if (chat != null) {
                        ku2.u(null, 2131751192, m41.b0(userInfoActivity), 2131623990, 36);
                    }
                    userInfoActivity.g0(true);
                    ya yaVar2 = userInfoActivity.y;
                    if (yaVar2 != null) {
                        yaVar2.h3.O(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
