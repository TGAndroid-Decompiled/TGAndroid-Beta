package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class qv8 implements qe2 {
    public final yk3 a;
    public final rv8 b;

    public qv8(rv8 rv8Var, yk3 yk3Var) {
        this.b = rv8Var;
        this.a = yk3Var;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.N1 = true;
        this.a.removeSelfFromStack();
        kr7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = kr7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override
    public final void a(TLRPC.User user) {
    }
}
