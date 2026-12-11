package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class a46 extends hw1 {
    public final l46 Zd;

    public a46(l46 l46Var) {
        super(null);
        this.Zd = l46Var;
    }

    @Override
    public final boolean Y7() {
        return false;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final Activity getParentActivity() {
        return am.X(this.Zd.getContext());
    }

    @Override
    public final ewb getResourceProvider() {
        return this.Zd.q1;
    }

    @Override
    public final TLRPC.User i() {
        return djc.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
