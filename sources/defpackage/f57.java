package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class f57 implements yca {
    public final o57 a;

    public f57(o57 o57Var) {
        this.a = o57Var;
    }

    @Override
    public final void E() {
        this.a.Q();
    }

    @Override
    public final void N(Location location) {
        o57 o57Var = this.a;
        TLRPC.User user = o57Var.x0;
        if (user != null && user.bot_inline_geo) {
            o57Var.A0 = location;
            o57Var.T(true, user, o57Var.s0, "");
        }
    }
}
