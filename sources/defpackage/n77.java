package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class n77 implements mga {
    public final w77 a;

    public n77(w77 w77Var) {
        this.a = w77Var;
    }

    @Override
    public final void g1() {
        this.a.Q();
    }

    @Override
    public final void q1(Location location) {
        w77 w77Var = this.a;
        TLRPC.User user = w77Var.x0;
        if (user != null && user.bot_inline_geo) {
            w77Var.A0 = location;
            w77Var.T(true, user, w77Var.s0, "");
        }
    }
}
