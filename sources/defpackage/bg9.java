package defpackage;

import android.content.Context;
public final class bg9 implements dg9 {
    public final Runnable a;
    public final p31 b;
    public final Context c;
    public final ysb d;
    public final Runnable e;

    public bg9(Runnable runnable, p31 p31Var, Context context, ysb ysbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = p31Var;
        this.c = context;
        this.d = ysbVar;
        this.e = runnable2;
    }

    @Override
    public final void e() {
        gl.e3(new zf9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void h() {
        gl.e3(new f49(this.a, this.b, (byte) 17), 200L);
    }

    @Override
    public final void m() {
        this.e.run();
    }
}
