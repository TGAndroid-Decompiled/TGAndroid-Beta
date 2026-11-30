package defpackage;

import android.os.Handler;
public final class hb3 implements bs3 {
    public final zr3 a;
    public wr3 b;
    public boolean c;
    public final ib3 d;

    public hb3(ib3 ib3Var, zr3 zr3Var) {
        this.d = ib3Var;
        this.a = zr3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        egc.X(handler, new fe2(this, (byte) 26));
    }
}
