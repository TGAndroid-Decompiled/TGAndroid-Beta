package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class h57 implements zca {
    public final q57 a;

    public h57(q57 q57Var) {
        this.a = q57Var;
    }

    @Override
    public final void E() {
        this.a.Q();
    }

    @Override
    public final void N(Location location) {
        q57 q57Var = this.a;
        TLRPC.User user = q57Var.x0;
        if (user != null && user.bot_inline_geo) {
            q57Var.A0 = location;
            q57Var.T(true, user, q57Var.s0, "");
        }
    }
}
