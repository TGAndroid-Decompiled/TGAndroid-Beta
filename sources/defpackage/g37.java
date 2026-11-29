package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class g37 implements faa {
    public final p37 a;

    public g37(p37 p37Var) {
        this.a = p37Var;
    }

    @Override
    public final void L() {
        this.a.Q();
    }

    @Override
    public final void O(Location location) {
        p37 p37Var = this.a;
        TLRPC.User user = p37Var.x0;
        if (user != null && user.bot_inline_geo) {
            p37Var.A0 = location;
            p37Var.T(true, user, p37Var.s0, "");
        }
    }
}
