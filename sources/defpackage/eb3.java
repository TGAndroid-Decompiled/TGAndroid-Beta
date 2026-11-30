package defpackage;

import android.os.Handler;
public final class eb3 implements yr3 {
    public final wr3 a;
    public tr3 b;
    public boolean c;
    public final fb3 d;

    public eb3(fb3 fb3Var, wr3 wr3Var) {
        this.d = fb3Var;
        this.a = wr3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        xec.X(handler, new ee2(this, (byte) 26));
    }
}
