package defpackage;

import android.os.Handler;
public final class rd3 implements nu3 {
    public final lu3 a;
    public iu3 b;
    public boolean c;
    public final sd3 d;

    public rd3(sd3 sd3Var, lu3 lu3Var) {
        this.d = sd3Var;
        this.a = lu3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        nmc.X(handler, new pe2(this, (byte) 28));
    }
}
