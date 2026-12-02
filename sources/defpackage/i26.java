package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class i26 extends bw1 {
    public final t26 Nd;

    public i26(t26 t26Var) {
        super(null);
        this.Nd = t26Var;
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
    public final stb getResourceProvider() {
        return this.Nd.K1;
    }

    @Override
    public final TLRPC.User i() {
        return ygc.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
