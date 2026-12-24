package defpackage;

import android.os.Handler;
public final class ld3 implements pu3 {
    public final nu3 a;
    public ku3 b;
    public boolean c;
    public final md3 d;

    public ld3(md3 md3Var, nu3 nu3Var) {
        this.d = md3Var;
        this.a = nu3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        spc.X(handler, new pe2(this, (byte) 28));
    }
}
