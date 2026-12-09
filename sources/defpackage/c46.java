package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class c46 extends kw1 {
    public final o46 Vd;

    public c46(o46 o46Var) {
        super(null);
        this.Vd = o46Var;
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
        return bm.X(this.Vd.getContext());
    }

    @Override
    public final iwb getResourceProvider() {
        return this.Vd.q1;
    }

    @Override
    public final TLRPC.User i() {
        return njc.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
