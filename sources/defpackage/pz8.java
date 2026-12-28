package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class pz8 implements if2 {
    public final zm3 a;
    public final qz8 b;

    public pz8(qz8 qz8Var, zm3 zm3Var) {
        this.b = qz8Var;
        this.a = zm3Var;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.Q1 = true;
        this.a.removeSelfFromStack();
        yv7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = yv7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override
    public final void a(qzc qzcVar) {
    }
}
