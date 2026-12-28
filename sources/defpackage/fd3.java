package defpackage;

import android.os.Handler;
public final class fd3 implements dv3 {
    public final bv3 a;
    public yu3 b;
    public boolean c;
    public final gd3 d;

    public fd3(gd3 gd3Var, bv3 bv3Var) {
        this.d = gd3Var;
        this.a = bv3Var;
    }

    @Override
    public final void release() {
        Handler handler = this.d.N;
        handler.getClass();
        t7f.c0(handler, new ed3(this, (byte) 0));
    }
}
