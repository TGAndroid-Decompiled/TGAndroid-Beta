package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class ew8 implements zd2 {
    public final jl3 a;
    public final fw8 b;

    public ew8(fw8 fw8Var, jl3 jl3Var) {
        this.b = fw8Var;
        this.a = jl3Var;
    }

    @Override
    public final void b(int i, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.Q1 = true;
        this.a.removeSelfFromStack();
        ws7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = ws7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override
    public final void a(s8d s8dVar) {
    }
}
