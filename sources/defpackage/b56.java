package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class b56 extends gw1 {
    public final m56 Yd;

    public b56(m56 m56Var) {
        super(null);
        this.Yd = m56Var;
    }

    @Override
    public final boolean U7() {
        return false;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final Activity getParentActivity() {
        return bm.X(this.Yd.getContext());
    }

    @Override
    public final cyb getResourceProvider() {
        return this.Yd.r1;
    }

    @Override
    public final TLRPC.User h() {
        return ilc.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
