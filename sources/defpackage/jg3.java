package defpackage;

import android.os.Handler;
public final class jg3 implements ky3 {
    public final iy3 a;
    public fy3 b;
    public boolean c;
    public final lg3 d;

    public jg3(lg3 lg3Var, iy3 iy3Var) {
        this.d = lg3Var;
        this.a = iy3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.N;
        handler.getClass();
        ayc.c0(handler, new mg2(this, (byte) 29));
    }
}
