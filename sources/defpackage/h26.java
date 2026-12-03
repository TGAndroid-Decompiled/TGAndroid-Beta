package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class h26 extends bw1 {
    public final s26 Nd;

    public h26(s26 s26Var) {
        super(null);
        this.Nd = s26Var;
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
        return ol.X(this.Nd.getContext());
    }

    @Override
    public final rtb getResourceProvider() {
        return this.Nd.K1;
    }

    @Override
    public final TLRPC.User i() {
        return xgc.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
