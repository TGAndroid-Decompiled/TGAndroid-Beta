package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class s87 implements lia {
    public final b97 a;

    public s87(b97 b97Var) {
        this.a = b97Var;
    }

    @Override
    public final void R1(Location location) {
        b97 b97Var = this.a;
        TLRPC.User user = b97Var.x0;
        if (user != null && user.bot_inline_geo) {
            b97Var.A0 = location;
            b97Var.T(true, user, b97Var.s0, "");
        }
    }

    @Override
    public final void z1() {
        this.a.Q();
    }
}
