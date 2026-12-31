package defpackage;

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
public final class b24 extends bdf {
    public final w34 b;

    public b24(w34 w34Var) {
        this.b = w34Var;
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
    public final boolean d(mx mxVar, MotionEvent motionEvent) {
        zw2 e = zw2.e();
        w34 w34Var = this.b;
        w34Var.getMeasuredHeight();
        return e.h(motionEvent, mxVar, w34Var.j2, w34Var.d2);
    }

    @Override
    public final boolean e(mx mxVar, t39 t39Var, MotionEvent motionEvent) {
        zw2 e = zw2.e();
        w34 w34Var = this.b;
        w34Var.getMeasuredHeight();
        return e.i(motionEvent, mxVar, t39Var, w34Var.j2, w34Var.d2);
    }

    @Override
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.x1.v(null, document, null, obj, null, z, i);
    }

    @Override
    public final void g(szc szcVar, boolean z) {
        w34 w34Var = this.b;
        w34Var.x1.l(szcVar);
        if (z) {
            w34Var.X(true);
        }
    }

    @Override
    public final void h(szc szcVar) {
        this.b.x1.z(szcVar);
    }

    @Override
    public final void i(String[] strArr) {
        this.b.a1 = strArr;
    }
}
