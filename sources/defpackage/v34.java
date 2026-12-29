package defpackage;

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
public final class v34 extends v4f {
    public final u54 b;

    public v34(u54 u54Var) {
        this.b = u54Var;
    }

    @Override
    public final boolean a() {
        return this.b.x1.b();
    }

    @Override
    public final String[] b() {
        return this.b.a1;
    }

    @Override
    public final boolean c() {
        return this.b.x1.e();
    }

    @Override
    public final boolean d(qx qxVar, MotionEvent motionEvent) {
        oy2 e = oy2.e();
        u54 u54Var = this.b;
        u54Var.getMeasuredHeight();
        return e.h(motionEvent, qxVar, u54Var.j2, u54Var.d2);
    }

    @Override
    public final boolean e(qx qxVar, c99 c99Var, MotionEvent motionEvent) {
        oy2 e = oy2.e();
        u54 u54Var = this.b;
        u54Var.getMeasuredHeight();
        return e.i(motionEvent, qxVar, c99Var, u54Var.j2, u54Var.d2);
    }

    @Override
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.x1.w(null, document, null, obj, null, z, i);
    }

    @Override
    public final void g(juc jucVar, boolean z) {
        u54 u54Var = this.b;
        u54Var.x1.m(jucVar);
        if (z) {
            u54Var.Y(true);
        }
    }

    @Override
    public final void h(juc jucVar) {
        this.b.x1.z(jucVar);
    }

    @Override
    public final void i(String[] strArr) {
        this.b.a1 = strArr;
    }
}
