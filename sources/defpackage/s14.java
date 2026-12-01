package defpackage;

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
public final class s14 extends cbc {
    public final x34 b;

    public s14(x34 x34Var) {
        this.b = x34Var;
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
    public final boolean d(vac vacVar, MotionEvent motionEvent) {
        vx2 e = vx2.e();
        x34 x34Var = this.b;
        x34Var.getMeasuredHeight();
        return e.h(motionEvent, vacVar, x34Var.h2, x34Var.a2);
    }

    @Override
    public final boolean e(vac vacVar, k89 k89Var, MotionEvent motionEvent) {
        vx2 e = vx2.e();
        x34 x34Var = this.b;
        x34Var.getMeasuredHeight();
        return e.i(motionEvent, vacVar, k89Var, x34Var.h2, x34Var.a2);
    }

    @Override
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        x34 x34Var = this.b;
        x34Var.u1.q(stickerSetCovered);
        if (z) {
            x34Var.Y(true);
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
