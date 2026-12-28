package defpackage;

import org.telegram.ui.UserInfoActivity;
public final class d6f implements d8f {
    public final byte a;
    public final UserInfoActivity b;

    public d6f(UserInfoActivity userInfoActivity, byte b) {
        this.a = b;
        this.b = userInfoActivity;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        UserInfoActivity userInfoActivity = this.b;
        switch (b) {
            case 0:
                userInfoActivity.N = (gqb) obj;
                xa xaVar = userInfoActivity.y;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                }
                userInfoActivity.n0(true);
                return;
            default:
                tub tubVar = (tub) obj;
                if (userInfoActivity.O != tubVar) {
                    userInfoActivity.O = tubVar;
                    if (tubVar != null) {
                        du2.v(null, 2131751156, u41.b0(userInfoActivity), 2131623990, 36);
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
