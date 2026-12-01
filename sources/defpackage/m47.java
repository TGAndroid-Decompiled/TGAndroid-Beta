package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class m47 implements kca {
    public final v47 a;

    public m47(v47 v47Var) {
        this.a = v47Var;
    }

    @Override
    public final void R() {
        this.a.Q();
    }

    @Override
    public final void V(Location location) {
        v47 v47Var = this.a;
        TLRPC.User user = v47Var.x0;
        if (user != null && user.bot_inline_geo) {
            v47Var.A0 = location;
            v47Var.T(true, user, v47Var.s0, "");
        }
    }
}
