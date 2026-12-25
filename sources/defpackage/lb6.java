package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class lb6 extends wx1 {
    public final wb6 ie;

    public lb6(wb6 wb6Var) {
        super(null);
        this.ie = wb6Var;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final boolean d8() {
        return false;
    }

    @Override
    public final Activity getParentActivity() {
        return cn.X(this.ie.getContext());
    }

    @Override
    public final z6c getResourceProvider() {
        return this.ie.v1;
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }

    @Override
    public final TLRPC.User j() {
        return yuc.h(this.currentAccount).f();
    }
}
