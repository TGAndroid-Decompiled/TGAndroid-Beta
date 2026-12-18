package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class fa6 extends zw1 {
    public final ra6 ce;

    public fa6(ra6 ra6Var) {
        super(null);
        this.ce = ra6Var;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final boolean b8() {
        return false;
    }

    @Override
    public final Activity getParentActivity() {
        return cm.X(this.ce.getContext());
    }

    @Override
    public final f6c getResourceProvider() {
        return this.ce.u1;
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }

    @Override
    public final TLRPC.User j() {
        return ztc.h(this.currentAccount).f();
    }
}
