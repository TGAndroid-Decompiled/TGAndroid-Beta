package defpackage;

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
public final class o14 extends a9c {
    public final t34 b;

    public o14(t34 t34Var) {
        this.b = t34Var;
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
    public final boolean d(t8c t8cVar, MotionEvent motionEvent) {
        xx2 e = xx2.e();
        t34 t34Var = this.b;
        t34Var.getMeasuredHeight();
        return e.h(motionEvent, t8cVar, t34Var.h2, t34Var.a2);
    }

    @Override
    public final boolean e(t8c t8cVar, u59 u59Var, MotionEvent motionEvent) {
        xx2 e = xx2.e();
        t34 t34Var = this.b;
        t34Var.getMeasuredHeight();
        return e.i(motionEvent, t8cVar, u59Var, t34Var.h2, t34Var.a2);
    }

    @Override
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        t34 t34Var = this.b;
        t34Var.u1.q(stickerSetCovered);
        if (z) {
            t34Var.Y(true);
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
