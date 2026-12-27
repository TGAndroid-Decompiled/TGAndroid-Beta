package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class hz9 implements w0a {
    public final sd7 a;
    public final jn0 b;
    public final uz9 c;

    public hz9(uz9 uz9Var, sd7 sd7Var, jn0 jn0Var) {
        this.c = uz9Var;
        this.a = sd7Var;
        this.b = jn0Var;
    }

    @Override
    public final void a() {
        sd7 sd7Var = this.a;
        sd7Var.a = (byte) 3;
        uz9 uz9Var = this.c;
        uz9Var.k4.remove(sd7Var);
        uz9Var.A4(this.b, sd7Var);
        uz9Var.s3.onContentChanged();
    }

    @Override
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            sd7 sd7Var = this.a;
            sd7Var.j = i;
            sd7Var.k = i2;
        }
        View L1 = this.c.L1(this.b);
        if (L1 instanceof r0a) {
            L1.requestLayout();
            L1.invalidate();
        }
    }

    @Override
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        sd7 sd7Var = this.a;
        sd7Var.g = photo;
        sd7Var.a = (byte) 2;
        TLRPC.PhotoSize y = hk4.y(photo.sizes, an.b1(false), false, null, false);
        if (y != null && (i = y.w) > 0 && (i2 = y.h) > 0) {
            sd7Var.j = i;
            sd7Var.k = i2;
        }
        jn0 jn0Var = this.b;
        TL_iv.PageBlock S3 = uz9.S3(jn0Var, sd7Var);
        if (S3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) S3).photo_id = photo.id;
        }
        uz9 uz9Var = this.c;
        uz9Var.k4.remove(sd7Var);
        uz9Var.x4(jn0Var);
        uz9Var.s3.onContentChanged();
    }

    @Override
    public final void d(TLRPC.Document document) {
        sd7 sd7Var = this.a;
        sd7Var.h = document;
        sd7Var.a = (byte) 2;
        jn0 jn0Var = this.b;
        TL_iv.PageBlock S3 = uz9.S3(jn0Var, sd7Var);
        if (S3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) S3).video_id = document.id;
        }
        uz9 uz9Var = this.c;
        uz9Var.k4.remove(sd7Var);
        uz9Var.x4(jn0Var);
        uz9Var.s3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        jn0 jn0Var = this.b;
        uz9 uz9Var = this.c;
        View L1 = uz9Var.L1(jn0Var);
        if (L1 instanceof r0a) {
            L1.requestLayout();
            L1.invalidate();
        }
        uz9Var.s3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }
}
