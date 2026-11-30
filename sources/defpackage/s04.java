package defpackage;

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
public final class s04 extends q8c {
    public final x24 b;

    public s04(x24 x24Var) {
        this.b = x24Var;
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
    public final boolean d(j8c j8cVar, MotionEvent motionEvent) {
        ax2 e = ax2.e();
        x24 x24Var = this.b;
        x24Var.getMeasuredHeight();
        return e.h(motionEvent, j8cVar, x24Var.h2, x24Var.a2);
    }

    @Override
    public final boolean e(j8c j8cVar, b69 b69Var, MotionEvent motionEvent) {
        ax2 e = ax2.e();
        x24 x24Var = this.b;
        x24Var.getMeasuredHeight();
        return e.i(motionEvent, j8cVar, b69Var, x24Var.h2, x24Var.a2);
    }

    @Override
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        x24 x24Var = this.b;
        x24Var.u1.q(stickerSetCovered);
        if (z) {
            x24Var.X(true);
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
