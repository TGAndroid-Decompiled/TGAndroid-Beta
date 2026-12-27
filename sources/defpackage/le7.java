package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class le7 implements spa {
    public final ue7 a;

    public le7(ue7 ue7Var) {
        this.a = ue7Var;
    }

    @Override
    public final void G1(Location location) {
        ue7 ue7Var = this.a;
        TLRPC.User user = ue7Var.A0;
        if (user != null && user.bot_inline_geo) {
            ue7Var.D0 = location;
            ue7Var.T(true, user, ue7Var.v0, "");
        }
    }

    @Override
    public final void q1() {
        this.a.Q();
    }
}
