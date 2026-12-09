package defpackage;

import android.os.Handler;
public final class fd3 implements zt3 {
    public final xt3 a;
    public ut3 b;
    public boolean c;
    public final gd3 d;

    public fd3(gd3 gd3Var, xt3 xt3Var) {
        this.d = gd3Var;
        this.a = xt3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        wkc.X(handler, new ed3(this, (byte) 0));
    }
}
