package defpackage;

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
public final class n24 extends ybc {
    public final s44 b;

    public n24(s44 s44Var) {
        this.b = s44Var;
    }

    @Override
    public final boolean a() {
        return this.b.u1.b();
    }

    @Override
    public final String[] b() {
        return this.b.X0;
    }

    @Override
    public final boolean c() {
        return this.b.u1.c();
    }

    @Override
    public final boolean d(rbc rbcVar, MotionEvent motionEvent) {
        py2 e = py2.e();
        s44 s44Var = this.b;
        s44Var.getMeasuredHeight();
        return e.h(motionEvent, rbcVar, s44Var.h2, s44Var.a2);
    }

    @Override
    public final boolean e(rbc rbcVar, d99 d99Var, MotionEvent motionEvent) {
        py2 e = py2.e();
        s44 s44Var = this.b;
        s44Var.getMeasuredHeight();
        return e.i(motionEvent, rbcVar, d99Var, s44Var.h2, s44Var.a2);
    }

    @Override
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        s44 s44Var = this.b;
        s44Var.u1.q(stickerSetCovered);
        if (z) {
            s44Var.Y(true);
        }
    }

    @Override
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        this.b.u1.i(stickerSetCovered);
    }

    @Override
    public final void i(String[] strArr) {
        this.b.X0 = strArr;
    }
}
