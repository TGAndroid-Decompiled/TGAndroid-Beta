package defpackage;

import android.os.Handler;
public final class ig3 implements iy3 {
    public final gy3 a;
    public dy3 b;
    public boolean c;
    public final jg3 d;

    public ig3(jg3 jg3Var, gy3 gy3Var) {
        this.d = jg3Var;
        this.a = gy3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.N;
        handler.getClass();
        swc.c0(handler, new hg3(this, (byte) 0));
    }
}
