package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class o16 extends ov1 {
    public final z16 Nd;

    public o16(z16 z16Var) {
        super(null);
        this.Nd = z16Var;
    }

    @Override
    public final boolean W7() {
        return false;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final Activity getParentActivity() {
        return gl.X(this.Nd.getContext());
    }

    @Override
    public final ysb getResourceProvider() {
        return this.Nd.G1;
    }

    @Override
    public final TLRPC.User i() {
        return bgc.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
