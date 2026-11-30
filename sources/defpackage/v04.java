package defpackage;

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
public final class v04 extends x9c {
    public final a34 b;

    public v04(a34 a34Var) {
        this.b = a34Var;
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
    public final boolean d(q9c q9cVar, MotionEvent motionEvent) {
        cx2 e = cx2.e();
        a34 a34Var = this.b;
        a34Var.getMeasuredHeight();
        return e.h(motionEvent, q9cVar, a34Var.h2, a34Var.a2);
    }

    @Override
    public final boolean e(q9c q9cVar, h79 h79Var, MotionEvent motionEvent) {
        cx2 e = cx2.e();
        a34 a34Var = this.b;
        a34Var.getMeasuredHeight();
        return e.i(motionEvent, q9cVar, h79Var, a34Var.h2, a34Var.a2);
    }

    @Override
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        a34 a34Var = this.b;
        a34Var.u1.q(stickerSetCovered);
        if (z) {
            a34Var.Y(true);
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
