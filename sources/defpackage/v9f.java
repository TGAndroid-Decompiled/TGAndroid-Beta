package defpackage;

import org.telegram.ui.UserInfoActivity;
public final class v9f implements ubf {
    public final byte a;
    public final UserInfoActivity b;

    public v9f(UserInfoActivity userInfoActivity, byte b) {
        this.a = b;
        this.b = userInfoActivity;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        UserInfoActivity userInfoActivity = this.b;
        switch (b) {
            case 0:
                userInfoActivity.N = (osb) obj;
                xa xaVar = userInfoActivity.y;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                }
                userInfoActivity.n0(true);
                return;
            default:
                bxb bxbVar = (bxb) obj;
                if (userInfoActivity.O != bxbVar) {
                    userInfoActivity.O = bxbVar;
                    if (bxbVar != null) {
                        eu2.v(null, 2131751156, v41.b0(userInfoActivity), 2131623990, 36);
                    }
                    userInfoActivity.n0(true);
                    xa xaVar2 = userInfoActivity.y;
                    if (xaVar2 != null) {
                        xaVar2.j3.O(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
