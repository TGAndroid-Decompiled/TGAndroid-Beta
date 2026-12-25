package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class ee7 implements apa {
    public final ne7 a;

    public ee7(ne7 ne7Var) {
        this.a = ne7Var;
    }

    @Override
    public final void C1(Location location) {
        ne7 ne7Var = this.a;
        TLRPC.User user = ne7Var.A0;
        if (user != null && user.bot_inline_geo) {
            ne7Var.D0 = location;
            ne7Var.T(true, user, ne7Var.v0, "");
        }
    }

    @Override
    public final void m1() {
        this.a.Q();
    }
}
