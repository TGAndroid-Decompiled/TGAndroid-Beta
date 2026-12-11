package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class p67 implements efa {
    public final y67 a;

    public p67(y67 y67Var) {
        this.a = y67Var;
    }

    @Override
    public final void H() {
        this.a.Q();
    }

    @Override
    public final void K(Location location) {
        y67 y67Var = this.a;
        TLRPC.User user = y67Var.x0;
        if (user != null && user.bot_inline_geo) {
            y67Var.A0 = location;
            y67Var.T(true, user, y67Var.s0, "");
        }
    }
}
