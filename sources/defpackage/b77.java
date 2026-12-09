package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class b77 implements mfa {
    public final k77 a;

    public b77(k77 k77Var) {
        this.a = k77Var;
    }

    @Override
    public final void M() {
        this.a.Q();
    }

    @Override
    public final void S(Location location) {
        k77 k77Var = this.a;
        TLRPC.User user = k77Var.x0;
        if (user != null && user.bot_inline_geo) {
            k77Var.A0 = location;
            k77Var.T(true, user, k77Var.s0, "");
        }
    }
}
