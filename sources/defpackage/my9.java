package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class my9 implements c0a {
    public final ld7 a;
    public final mn0 b;
    public final az9 c;

    public my9(az9 az9Var, ld7 ld7Var, mn0 mn0Var) {
        this.c = az9Var;
        this.a = ld7Var;
        this.b = mn0Var;
    }

    @Override
    public final void a() {
        ld7 ld7Var = this.a;
        ld7Var.a = (byte) 3;
        az9 az9Var = this.c;
        az9Var.k4.remove(ld7Var);
        az9Var.A4(this.b, ld7Var);
        az9Var.s3.onContentChanged();
    }

    @Override
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            ld7 ld7Var = this.a;
            ld7Var.j = i;
            ld7Var.k = i2;
        }
        View L1 = this.c.L1(this.b);
        if (L1 instanceof xz9) {
            L1.requestLayout();
            L1.invalidate();
        }
    }

    @Override
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        ld7 ld7Var = this.a;
        ld7Var.g = photo;
        ld7Var.a = (byte) 2;
        TLRPC.PhotoSize y = mk4.y(photo.sizes, cn.b1(false), false, null, false);
        if (y != null && (i = y.w) > 0 && (i2 = y.h) > 0) {
            ld7Var.j = i;
            ld7Var.k = i2;
        }
        mn0 mn0Var = this.b;
        TL_iv.PageBlock S3 = az9.S3(mn0Var, ld7Var);
        if (S3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) S3).photo_id = photo.id;
        }
        az9 az9Var = this.c;
        az9Var.k4.remove(ld7Var);
        az9Var.x4(mn0Var);
        az9Var.s3.onContentChanged();
    }

    @Override
    public final void d(TLRPC.Document document) {
        ld7 ld7Var = this.a;
        ld7Var.h = document;
        ld7Var.a = (byte) 2;
        mn0 mn0Var = this.b;
        TL_iv.PageBlock S3 = az9.S3(mn0Var, ld7Var);
        if (S3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) S3).video_id = document.id;
        }
        az9 az9Var = this.c;
        az9Var.k4.remove(ld7Var);
        az9Var.x4(mn0Var);
        az9Var.s3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        mn0 mn0Var = this.b;
        az9 az9Var = this.c;
        View L1 = az9Var.L1(mn0Var);
        if (L1 instanceof xz9) {
            L1.requestLayout();
            L1.invalidate();
        }
        az9Var.s3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }
}
