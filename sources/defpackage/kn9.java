package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class kn9 implements ap9 {
    public final o47 a;
    public final kl0 b;
    public final xn9 c;

    public kn9(xn9 xn9Var, o47 o47Var, kl0 kl0Var) {
        this.c = xn9Var;
        this.a = o47Var;
        this.b = kl0Var;
    }

    @Override
    public final void a() {
        o47 o47Var = this.a;
        o47Var.a = (byte) 3;
        xn9 xn9Var = this.c;
        xn9Var.h4.remove(o47Var);
        xn9Var.y4(this.b, o47Var);
        xn9Var.p3.onContentChanged();
    }

    @Override
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            o47 o47Var = this.a;
            o47Var.j = i;
            o47Var.k = i2;
        }
        View J1 = this.c.J1(this.b);
        if (J1 instanceof uo9) {
            J1.requestLayout();
            J1.invalidate();
        }
    }

    @Override
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        o47 o47Var = this.a;
        o47Var.g = photo;
        o47Var.a = (byte) 2;
        TLRPC.PhotoSize x = qe4.x(photo.sizes, pl.Z0(false), false, null, false);
        if (x != null && (i = x.w) > 0 && (i2 = x.h) > 0) {
            o47Var.j = i;
            o47Var.k = i2;
        }
        kl0 kl0Var = this.b;
        TL_iv.PageBlock Q3 = xn9.Q3(kl0Var, o47Var);
        if (Q3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) Q3).photo_id = photo.id;
        }
        xn9 xn9Var = this.c;
        xn9Var.h4.remove(o47Var);
        xn9Var.v4(kl0Var);
        xn9Var.p3.onContentChanged();
    }

    @Override
    public final void d(TLRPC.Document document) {
        o47 o47Var = this.a;
        o47Var.h = document;
        o47Var.a = (byte) 2;
        kl0 kl0Var = this.b;
        TL_iv.PageBlock Q3 = xn9.Q3(kl0Var, o47Var);
        if (Q3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) Q3).video_id = document.id;
        }
        xn9 xn9Var = this.c;
        xn9Var.h4.remove(o47Var);
        xn9Var.v4(kl0Var);
        xn9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        kl0 kl0Var = this.b;
        xn9 xn9Var = this.c;
        View J1 = xn9Var.J1(kl0Var);
        if (J1 instanceof uo9) {
            J1.requestLayout();
            J1.invalidate();
        }
        xn9Var.p3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }
}
