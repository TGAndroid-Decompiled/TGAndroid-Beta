package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class r57 implements gea {
    public final a67 a;

    public r57(a67 a67Var) {
        this.a = a67Var;
    }

    @Override
    public final void L() {
        this.a.Q();
    }

    @Override
    public final void O(Location location) {
        a67 a67Var = this.a;
        TLRPC.User user = a67Var.x0;
        if (user != null && user.bot_inline_geo) {
            a67Var.A0 = location;
            a67Var.T(true, user, a67Var.s0, "");
        }
    }
}
