package defpackage;

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
public final class t24 extends hec {
    public final y44 b;

    public t24(y44 y44Var) {
        this.b = y44Var;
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
    public final boolean d(aec aecVar, MotionEvent motionEvent) {
        vy2 e = vy2.e();
        y44 y44Var = this.b;
        y44Var.getMeasuredHeight();
        return e.h(motionEvent, aecVar, y44Var.h2, y44Var.a2);
    }

    @Override
    public final boolean e(aec aecVar, cb9 cb9Var, MotionEvent motionEvent) {
        vy2 e = vy2.e();
        y44 y44Var = this.b;
        y44Var.getMeasuredHeight();
        return e.i(motionEvent, aecVar, cb9Var, y44Var.h2, y44Var.a2);
    }

    @Override
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        y44 y44Var = this.b;
        y44Var.u1.q(stickerSetCovered);
        if (z) {
            y44Var.Y(true);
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
