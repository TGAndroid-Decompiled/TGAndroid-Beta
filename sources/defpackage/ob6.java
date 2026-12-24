package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class ob6 extends yx1 {
    public final zb6 ie;

    public ob6(zb6 zb6Var) {
        super(null);
        this.ie = zb6Var;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final boolean c8() {
        return false;
    }

    @Override
    public final Activity getParentActivity() {
        return cn.X(this.ie.getContext());
    }

    @Override
    public final h8c getResourceProvider() {
        return this.ie.v1;
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }

    @Override
    public final TLRPC.User j() {
        return hwc.h(this.currentAccount).f();
    }
}
