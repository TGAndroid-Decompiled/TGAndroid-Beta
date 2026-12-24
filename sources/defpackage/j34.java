package defpackage;

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
public final class j34 extends ajc {
    public final n54 b;

    public j34(n54 n54Var) {
        this.b = n54Var;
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
    public final boolean d(tic ticVar, MotionEvent motionEvent) {
        fz2 e = fz2.e();
        n54 n54Var = this.b;
        n54Var.getMeasuredHeight();
        return e.h(motionEvent, ticVar, n54Var.g2, n54Var.a2);
    }

    @Override
    public final boolean e(tic ticVar, fe9 fe9Var, MotionEvent motionEvent) {
        fz2 e = fz2.e();
        n54 n54Var = this.b;
        n54Var.getMeasuredHeight();
        return e.i(motionEvent, ticVar, fe9Var, n54Var.g2, n54Var.a2);
    }

    @Override
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        n54 n54Var = this.b;
        n54Var.u1.q(stickerSetCovered);
        if (z) {
            n54Var.X(true);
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
