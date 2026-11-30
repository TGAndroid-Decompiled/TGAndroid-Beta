package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class m27 implements aaa {
    public final v27 a;

    public m27(v27 v27Var) {
        this.a = v27Var;
    }

    @Override
    public final void O() {
        this.a.Q();
    }

    @Override
    public final void T(Location location) {
        v27 v27Var = this.a;
        TLRPC.User user = v27Var.x0;
        if (user != null && user.bot_inline_geo) {
            v27Var.A0 = location;
            v27Var.T(true, user, v27Var.s0, "");
        }
    }
}
