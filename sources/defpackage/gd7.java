package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class gd7 implements joa {
    public final pd7 a;

    public gd7(pd7 pd7Var) {
        this.a = pd7Var;
    }

    @Override
    public final void K0(Location location) {
        pd7 pd7Var = this.a;
        TLRPC.User user = pd7Var.A0;
        if (user != null && user.bot_inline_geo) {
            pd7Var.D0 = location;
            pd7Var.T(true, user, pd7Var.v0, "");
        }
    }

    @Override
    public final void z0() {
        this.a.Q();
    }
}
