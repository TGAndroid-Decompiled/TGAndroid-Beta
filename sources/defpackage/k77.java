package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class k77 implements jga {
    public final t77 a;

    public k77(t77 t77Var) {
        this.a = t77Var;
    }

    @Override
    public final void g1() {
        this.a.Q();
    }

    @Override
    public final void q1(Location location) {
        t77 t77Var = this.a;
        TLRPC.User user = t77Var.x0;
        if (user != null && user.bot_inline_geo) {
            t77Var.A0 = location;
            t77Var.T(true, user, t77Var.s0, "");
        }
    }
}
