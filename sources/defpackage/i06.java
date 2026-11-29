package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class i06 extends zv1 {
    public final t06 Md;

    public i06(t06 t06Var) {
        super(null);
        this.Md = t06Var;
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
        return hm.W(this.Md.getContext());
    }

    @Override
    public final wqb getResourceProvider() {
        return this.Md.G1;
    }

    @Override
    public final TLRPC.User i() {
        return aec.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
