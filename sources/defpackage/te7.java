package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class te7 implements aqa {
    public final cf7 a;

    public te7(cf7 cf7Var) {
        this.a = cf7Var;
    }

    @Override
    public final void D1(Location location) {
        cf7 cf7Var = this.a;
        TLRPC.User user = cf7Var.A0;
        if (user != null && user.bot_inline_geo) {
            cf7Var.D0 = location;
            cf7Var.T(true, user, cf7Var.v0, "");
        }
    }

    @Override
    public final void n1() {
        this.a.Q();
    }
}
