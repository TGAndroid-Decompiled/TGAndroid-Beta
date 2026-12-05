package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class s26 extends bw1 {
    public final d36 Vd;

    public s26(d36 d36Var) {
        super(null);
        this.Vd = d36Var;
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
        return pl.X(this.Vd.getContext());
    }

    @Override
    public final hvb getResourceProvider() {
        return this.Vd.K1;
    }

    @Override
    public final TLRPC.User h() {
        return nic.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
