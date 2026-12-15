package defpackage;

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
public final class k34 extends lgc {
    public final p54 b;

    public k34(p54 p54Var) {
        this.b = p54Var;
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
    public final boolean d(egc egcVar, MotionEvent motionEvent) {
        iz2 e = iz2.e();
        p54 p54Var = this.b;
        p54Var.getMeasuredHeight();
        return e.h(motionEvent, egcVar, p54Var.h2, p54Var.a2);
    }

    @Override
    public final boolean e(egc egcVar, jc9 jc9Var, MotionEvent motionEvent) {
        iz2 e = iz2.e();
        p54 p54Var = this.b;
        p54Var.getMeasuredHeight();
        return e.i(motionEvent, egcVar, jc9Var, p54Var.h2, p54Var.a2);
    }

    @Override
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        p54 p54Var = this.b;
        p54Var.u1.q(stickerSetCovered);
        if (z) {
            p54Var.Y(true);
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
