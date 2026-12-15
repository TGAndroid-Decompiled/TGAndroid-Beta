package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class q77 implements pga {
    public final z77 a;

    public q77(z77 z77Var) {
        this.a = z77Var;
    }

    @Override
    public final void g1() {
        this.a.Q();
    }

    @Override
    public final void q1(Location location) {
        z77 z77Var = this.a;
        TLRPC.User user = z77Var.x0;
        if (user != null && user.bot_inline_geo) {
            z77Var.A0 = location;
            z77Var.T(true, user, z77Var.s0, "");
        }
    }
}
