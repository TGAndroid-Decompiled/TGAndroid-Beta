package defpackage;

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
public final class e64 extends bpc {
    public final i84 b;

    public e64(i84 i84Var) {
        this.b = i84Var;
    }

    @Override
    public final boolean a() {
        return this.b.x1.b();
    }

    @Override
    public final String[] b() {
        return this.b.a1;
    }

    @Override
    public final boolean c() {
        return this.b.x1.d();
    }

    @Override
    public final boolean d(uoc uocVar, MotionEvent motionEvent) {
        n03 e = n03.e();
        i84 i84Var = this.b;
        i84Var.getMeasuredHeight();
        return e.h(motionEvent, uocVar, i84Var.j2, i84Var.d2);
    }

    @Override
    public final boolean e(uoc uocVar, fj9 fj9Var, MotionEvent motionEvent) {
        n03 e = n03.e();
        i84 i84Var = this.b;
        i84Var.getMeasuredHeight();
        return e.i(motionEvent, uocVar, fj9Var, i84Var.j2, i84Var.d2);
    }

    @Override
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.x1.x(null, document, null, obj, null, z, i);
    }

    @Override
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        i84 i84Var = this.b;
        i84Var.x1.q(stickerSetCovered);
        if (z) {
            i84Var.X(true);
        }
    }

    @Override
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        this.b.x1.i(stickerSetCovered);
    }

    @Override
    public final void i(String[] strArr) {
        this.b.a1 = strArr;
    }
}
