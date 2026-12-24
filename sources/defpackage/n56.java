package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class n56 extends zv1 {
    public final y56 be;

    public n56(y56 y56Var) {
        super(null);
        this.be = y56Var;
    }

    @Override
    public final boolean V7() {
        return false;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final Activity getParentActivity() {
        return bm.X(this.be.getContext());
    }

    @Override
    public final k0c getResourceProvider() {
        return this.be.s1;
    }

    @Override
    public final TLRPC.User i() {
        return znc.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
