package defpackage;

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
public final class l74 extends grc {
    public final p94 b;

    public l74(p94 p94Var) {
        this.b = p94Var;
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
    public final boolean d(zqc zqcVar, MotionEvent motionEvent) {
        p13 e = p13.e();
        p94 p94Var = this.b;
        p94Var.getMeasuredHeight();
        return e.h(motionEvent, zqcVar, p94Var.j2, p94Var.d2);
    }

    @Override
    public final boolean e(zqc zqcVar, ng9 ng9Var, MotionEvent motionEvent) {
        p13 e = p13.e();
        p94 p94Var = this.b;
        p94Var.getMeasuredHeight();
        return e.i(motionEvent, zqcVar, ng9Var, p94Var.j2, p94Var.d2);
    }

    @Override
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.x1.x(null, document, null, obj, null, z, i);
    }

    @Override
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        p94 p94Var = this.b;
        p94Var.x1.q(stickerSetCovered);
        if (z) {
            p94Var.X(true);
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
