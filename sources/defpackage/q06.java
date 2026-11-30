package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class q06 extends cv1 {
    public final b16 Nd;

    public q06(b16 b16Var) {
        super(null);
        this.Nd = b16Var;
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
        return hl.X(this.Nd.getContext());
    }

    @Override
    public final trb getResourceProvider() {
        return this.Nd.G1;
    }

    @Override
    public final TLRPC.User i() {
        return wec.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
