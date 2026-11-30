package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class nz5 extends cv1 {
    public final yz5 Kd;

    public nz5(yz5 yz5Var) {
        super(null);
        this.Kd = yz5Var;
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
        return gl.X(this.Kd.getContext());
    }

    @Override
    public final kqb getResourceProvider() {
        return this.Kd.A1;
    }

    @Override
    public final TLRPC.User h() {
        return pdc.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
