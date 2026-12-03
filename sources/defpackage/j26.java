package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class j26 extends cw1 {
    public final u26 Qd;

    public j26(u26 u26Var) {
        super(null);
        this.Qd = u26Var;
    }

    @Override
    public final boolean X7() {
        return false;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final Activity getParentActivity() {
        return pl.X(this.Qd.getContext());
    }

    @Override
    public final stb getResourceProvider() {
        return this.Qd.K1;
    }

    @Override
    public final TLRPC.User i() {
        return ygc.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
