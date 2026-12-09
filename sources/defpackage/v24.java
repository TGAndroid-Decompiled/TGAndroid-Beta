package defpackage;

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
public final class v24 extends mec {
    public final a54 b;

    public v24(a54 a54Var) {
        this.b = a54Var;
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
    public final boolean d(fec fecVar, MotionEvent motionEvent) {
        yy2 e = yy2.e();
        a54 a54Var = this.b;
        a54Var.getMeasuredHeight();
        return e.h(motionEvent, fecVar, a54Var.h2, a54Var.a2);
    }

    @Override
    public final boolean e(fec fecVar, lb9 lb9Var, MotionEvent motionEvent) {
        yy2 e = yy2.e();
        a54 a54Var = this.b;
        a54Var.getMeasuredHeight();
        return e.i(motionEvent, fecVar, lb9Var, a54Var.h2, a54Var.a2);
    }

    @Override
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        a54 a54Var = this.b;
        a54Var.u1.q(stickerSetCovered);
        if (z) {
            a54Var.Y(true);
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
