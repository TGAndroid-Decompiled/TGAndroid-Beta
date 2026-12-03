package defpackage;

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
public final class m24 extends xbc {
    public final r44 b;

    public m24(r44 r44Var) {
        this.b = r44Var;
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
    public final boolean d(qbc qbcVar, MotionEvent motionEvent) {
        oy2 e = oy2.e();
        r44 r44Var = this.b;
        r44Var.getMeasuredHeight();
        return e.h(motionEvent, qbcVar, r44Var.h2, r44Var.a2);
    }

    @Override
    public final boolean e(qbc qbcVar, c99 c99Var, MotionEvent motionEvent) {
        oy2 e = oy2.e();
        r44 r44Var = this.b;
        r44Var.getMeasuredHeight();
        return e.i(motionEvent, qbcVar, c99Var, r44Var.h2, r44Var.a2);
    }

    @Override
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        r44 r44Var = this.b;
        r44Var.u1.q(stickerSetCovered);
        if (z) {
            r44Var.Y(true);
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
