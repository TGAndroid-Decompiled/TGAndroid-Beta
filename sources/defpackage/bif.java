package defpackage;

import org.telegram.ui.UserInfoActivity;
public final class bif implements yjf {
    public final byte a;
    public final UserInfoActivity b;

    public bif(UserInfoActivity userInfoActivity, byte b) {
        this.a = b;
        this.b = userInfoActivity;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        UserInfoActivity userInfoActivity = this.b;
        switch (b) {
            case 0:
                userInfoActivity.N = (elb) obj;
                za zaVar = userInfoActivity.y;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
                userInfoActivity.m0(true);
                return;
            default:
                iqb iqbVar = (iqb) obj;
                if (userInfoActivity.O != iqbVar) {
                    userInfoActivity.O = iqbVar;
                    if (iqbVar != null) {
                        os2.v(null, 2131751156, j41.b0(userInfoActivity), 2131623990, 36);
                    }
                    userInfoActivity.m0(true);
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
