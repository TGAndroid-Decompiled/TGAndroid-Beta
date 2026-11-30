package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class kk9 implements zl9 {
    public final t17 a;
    public final mk0 b;
    public final xk9 c;

    public kk9(xk9 xk9Var, t17 t17Var, mk0 mk0Var) {
        this.c = xk9Var;
        this.a = t17Var;
        this.b = mk0Var;
    }

    @Override
    public final void a() {
        t17 t17Var = this.a;
        t17Var.a = (byte) 3;
        xk9 xk9Var = this.c;
        xk9Var.h4.remove(t17Var);
        xk9Var.u4(this.b, t17Var);
        xk9Var.p3.onContentChanged();
    }

    @Override
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            t17 t17Var = this.a;
            t17Var.j = i;
            t17Var.k = i2;
        }
        View F1 = this.c.F1(this.b);
        if (F1 instanceof ul9) {
            F1.requestLayout();
            F1.invalidate();
        }
    }

    @Override
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        t17 t17Var = this.a;
        t17Var.g = photo;
        t17Var.a = (byte) 2;
        TLRPC.PhotoSize x = tc4.x(photo.sizes, gl.Z0(false), false, null, false);
        if (x != null && (i = x.w) > 0 && (i2 = x.h) > 0) {
            t17Var.j = i;
            t17Var.k = i2;
        }
        mk0 mk0Var = this.b;
        TL_iv.PageBlock M3 = xk9.M3(mk0Var, t17Var);
        if (M3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) M3).photo_id = photo.id;
        }
        xk9 xk9Var = this.c;
        xk9Var.h4.remove(t17Var);
        xk9Var.r4(mk0Var);
        xk9Var.p3.onContentChanged();
    }

    @Override
    public final void d(TLRPC.Document document) {
        t17 t17Var = this.a;
        t17Var.h = document;
        t17Var.a = (byte) 2;
        mk0 mk0Var = this.b;
        TL_iv.PageBlock M3 = xk9.M3(mk0Var, t17Var);
        if (M3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) M3).video_id = document.id;
        }
        xk9 xk9Var = this.c;
        xk9Var.h4.remove(t17Var);
        xk9Var.r4(mk0Var);
        xk9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        mk0 mk0Var = this.b;
        xk9 xk9Var = this.c;
        View F1 = xk9Var.F1(mk0Var);
        if (F1 instanceof ul9) {
            F1.requestLayout();
            F1.invalidate();
        }
        xk9Var.p3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }
}
