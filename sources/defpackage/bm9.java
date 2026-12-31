package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class bm9 implements qn9 {
    public final f47 a;
    public final hm0 b;
    public final om9 c;

    public bm9(om9 om9Var, f47 f47Var, hm0 hm0Var) {
        this.c = om9Var;
        this.a = f47Var;
        this.b = hm0Var;
    }

    @Override
    public final void a() {
        f47 f47Var = this.a;
        f47Var.a = (byte) 3;
        om9 om9Var = this.c;
        om9Var.k4.remove(f47Var);
        om9Var.A4(this.b, f47Var);
        om9Var.s3.onContentChanged();
    }

    @Override
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            f47 f47Var = this.a;
            f47Var.j = i;
            f47Var.k = i2;
        }
        View L1 = this.c.L1(this.b);
        if (L1 instanceof ln9) {
            L1.requestLayout();
            L1.invalidate();
        }
    }

    @Override
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        f47 f47Var = this.a;
        f47Var.g = photo;
        f47Var.a = (byte) 2;
        TLRPC.PhotoSize y = le4.y(photo.sizes, pm.b1(false), false, null, false);
        if (y != null && (i = y.w) > 0 && (i2 = y.h) > 0) {
            f47Var.j = i;
            f47Var.k = i2;
        }
        hm0 hm0Var = this.b;
        wjc S3 = om9.S3(hm0Var, f47Var);
        if (S3 instanceof jlc) {
            ((jlc) S3).photo_id = photo.id;
        }
        om9 om9Var = this.c;
        om9Var.k4.remove(f47Var);
        om9Var.x4(hm0Var);
        om9Var.s3.onContentChanged();
    }

    @Override
    public final void d(TLRPC.Document document) {
        f47 f47Var = this.a;
        f47Var.h = document;
        f47Var.a = (byte) 2;
        hm0 hm0Var = this.b;
        wjc S3 = om9.S3(hm0Var, f47Var);
        if (S3 instanceof wlc) {
            ((wlc) S3).video_id = document.id;
        }
        om9 om9Var = this.c;
        om9Var.k4.remove(f47Var);
        om9Var.x4(hm0Var);
        om9Var.s3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        hm0 hm0Var = this.b;
        om9 om9Var = this.c;
        View L1 = om9Var.L1(hm0Var);
        if (L1 instanceof ln9) {
            L1.requestLayout();
            L1.invalidate();
        }
        om9Var.s3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }
}
