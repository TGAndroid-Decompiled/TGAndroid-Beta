package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class g57 implements zca {
    public final p57 a;

    public g57(p57 p57Var) {
        this.a = p57Var;
    }

    @Override
    public final void E() {
        this.a.Q();
    }

    @Override
    public final void N(Location location) {
        p57 p57Var = this.a;
        TLRPC.User user = p57Var.x0;
        if (user != null && user.bot_inline_geo) {
            p57Var.A0 = location;
            p57Var.T(true, user, p57Var.s0, "");
        }
    }
}
