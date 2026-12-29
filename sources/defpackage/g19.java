package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class g19 implements jf2 {
    public final an3 a;
    public final h19 b;

    public g19(h19 h19Var, an3 an3Var) {
        this.b = h19Var;
        this.a = an3Var;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.Q1 = true;
        this.a.removeSelfFromStack();
        ex7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = ex7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override
    public final void a(k2d k2dVar) {
    }
}
