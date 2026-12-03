package defpackage;

import android.os.Handler;
public final class uc3 implements pt3 {
    public final nt3 a;
    public kt3 b;
    public boolean c;
    public final vc3 d;

    public uc3(vc3 vc3Var, nt3 nt3Var) {
        this.d = vc3Var;
        this.a = nt3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        gic.X(handler, new be2(this, (byte) 28));
    }
}
