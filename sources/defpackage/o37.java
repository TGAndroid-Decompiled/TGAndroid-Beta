package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class o37 implements gba {
    public final x37 a;

    public o37(x37 x37Var) {
        this.a = x37Var;
    }

    @Override
    public final void L() {
        this.a.Q();
    }

    @Override
    public final void P(Location location) {
        x37 x37Var = this.a;
        TLRPC.User user = x37Var.x0;
        if (user != null && user.bot_inline_geo) {
            x37Var.A0 = location;
            x37Var.T(true, user, x37Var.s0, "");
        }
    }
}
