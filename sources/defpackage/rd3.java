package defpackage;

import android.os.Handler;
public final class rd3 implements ou3 {
    public final mu3 a;
    public ju3 b;
    public boolean c;
    public final sd3 d;

    public rd3(sd3 sd3Var, mu3 mu3Var) {
        this.d = sd3Var;
        this.a = mu3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        pmc.X(handler, new pe2(this, (byte) 28));
    }
}
