package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class gb6 extends rx1 {
    public final rb6 je;

    public gb6(rb6 rb6Var) {
        super(null);
        this.je = rb6Var;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final boolean g8() {
        return false;
    }

    @Override
    public final Activity getParentActivity() {
        return an.X(this.je.getContext());
    }

    @Override
    public final krd getResourceProvider() {
        return this.je.v1;
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }

    @Override
    public final TLRPC.User j() {
        return mfe.h(this.currentAccount).f();
    }
}
