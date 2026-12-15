package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class o77 implements nga {
    public final x77 a;

    public o77(x77 x77Var) {
        this.a = x77Var;
    }

    @Override
    public final void g1() {
        this.a.Q();
    }

    @Override
    public final void q1(Location location) {
        x77 x77Var = this.a;
        TLRPC.User user = x77Var.x0;
        if (user != null && user.bot_inline_geo) {
            x77Var.A0 = location;
            x77Var.T(true, user, x77Var.s0, "");
        }
    }
}
