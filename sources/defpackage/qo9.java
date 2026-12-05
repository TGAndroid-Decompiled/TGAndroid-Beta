package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class qo9 implements fq9 {
    public final y47 a;
    public final kl0 b;
    public final dp9 c;

    public qo9(dp9 dp9Var, y47 y47Var, kl0 kl0Var) {
        this.c = dp9Var;
        this.a = y47Var;
        this.b = kl0Var;
    }

    @Override
    public final void a() {
        y47 y47Var = this.a;
        y47Var.a = (byte) 3;
        dp9 dp9Var = this.c;
        dp9Var.h4.remove(y47Var);
        dp9Var.x4(this.b, y47Var);
        dp9Var.p3.onContentChanged();
    }

    @Override
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            y47 y47Var = this.a;
            y47Var.j = i;
            y47Var.k = i2;
        }
        View I1 = this.c.I1(this.b);
        if (I1 instanceof aq9) {
            I1.requestLayout();
            I1.invalidate();
        }
    }

    @Override
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        y47 y47Var = this.a;
        y47Var.g = photo;
        y47Var.a = (byte) 2;
        TLRPC.PhotoSize x = ze4.x(photo.sizes, pl.Z0(false), false, null, false);
        if (x != null && (i = x.w) > 0 && (i2 = x.h) > 0) {
            y47Var.j = i;
            y47Var.k = i2;
        }
        kl0 kl0Var = this.b;
        TL_iv.PageBlock P3 = dp9.P3(kl0Var, y47Var);
        if (P3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) P3).photo_id = photo.id;
        }
        dp9 dp9Var = this.c;
        dp9Var.h4.remove(y47Var);
        dp9Var.u4(kl0Var);
        dp9Var.p3.onContentChanged();
    }

    @Override
    public final void d(TLRPC.Document document) {
        y47 y47Var = this.a;
        y47Var.h = document;
        y47Var.a = (byte) 2;
        kl0 kl0Var = this.b;
        TL_iv.PageBlock P3 = dp9.P3(kl0Var, y47Var);
        if (P3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) P3).video_id = document.id;
        }
        dp9 dp9Var = this.c;
        dp9Var.h4.remove(y47Var);
        dp9Var.u4(kl0Var);
        dp9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        kl0 kl0Var = this.b;
        dp9 dp9Var = this.c;
        View I1 = dp9Var.I1(kl0Var);
        if (I1 instanceof aq9) {
            I1.requestLayout();
            I1.invalidate();
        }
        dp9Var.p3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }
}
