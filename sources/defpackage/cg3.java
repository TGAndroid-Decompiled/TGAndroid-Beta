package defpackage;

import android.os.Handler;
public final class cg3 implements ey3 {
    public final cy3 a;
    public zx3 b;
    public boolean c;
    public final dg3 d;

    public cg3(dg3 dg3Var, cy3 cy3Var) {
        this.d = dg3Var;
        this.a = cy3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.N;
        handler.getClass();
        ghe.c0(handler, new bg3(this, (byte) 0));
    }
}
