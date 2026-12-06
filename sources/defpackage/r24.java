package defpackage;

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
public final class r24 extends sdc {
    public final w44 b;

    public r24(w44 w44Var) {
        this.b = w44Var;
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
    public final boolean d(ldc ldcVar, MotionEvent motionEvent) {
        ty2 e = ty2.e();
        w44 w44Var = this.b;
        w44Var.getMeasuredHeight();
        return e.h(motionEvent, ldcVar, w44Var.h2, w44Var.a2);
    }

    @Override
    public final boolean e(ldc ldcVar, ua9 ua9Var, MotionEvent motionEvent) {
        ty2 e = ty2.e();
        w44 w44Var = this.b;
        w44Var.getMeasuredHeight();
        return e.i(motionEvent, ldcVar, ua9Var, w44Var.h2, w44Var.a2);
    }

    @Override
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        w44 w44Var = this.b;
        w44Var.u1.q(stickerSetCovered);
        if (z) {
            w44Var.Y(true);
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
