package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class n16 extends ov1 {
    public final y16 Nd;

    public n16(y16 y16Var) {
        super(null);
        this.Nd = y16Var;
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
        return gl.X(this.Nd.getContext());
    }

    @Override
    public final atb getResourceProvider() {
        return this.Nd.G1;
    }

    @Override
    public final TLRPC.User i() {
        return dgc.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
