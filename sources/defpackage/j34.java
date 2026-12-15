package defpackage;

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
public final class j34 extends hgc {
    public final o54 b;

    public j34(o54 o54Var) {
        this.b = o54Var;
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
    public final boolean d(agc agcVar, MotionEvent motionEvent) {
        iz2 e = iz2.e();
        o54 o54Var = this.b;
        o54Var.getMeasuredHeight();
        return e.h(motionEvent, agcVar, o54Var.h2, o54Var.a2);
    }

    @Override
    public final boolean e(agc agcVar, gc9 gc9Var, MotionEvent motionEvent) {
        iz2 e = iz2.e();
        o54 o54Var = this.b;
        o54Var.getMeasuredHeight();
        return e.i(motionEvent, agcVar, gc9Var, o54Var.h2, o54Var.a2);
    }

    @Override
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        o54 o54Var = this.b;
        o54Var.u1.q(stickerSetCovered);
        if (z) {
            o54Var.Y(true);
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
