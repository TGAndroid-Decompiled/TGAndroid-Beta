package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class n47 implements jca {
    public final w47 a;

    public n47(w47 w47Var) {
        this.a = w47Var;
    }

    @Override
    public final void R() {
        this.a.Q();
    }

    @Override
    public final void V(Location location) {
        w47 w47Var = this.a;
        TLRPC.User user = w47Var.x0;
        if (user != null && user.bot_inline_geo) {
            w47Var.A0 = location;
            w47Var.T(true, user, w47Var.s0, "");
        }
    }
}
