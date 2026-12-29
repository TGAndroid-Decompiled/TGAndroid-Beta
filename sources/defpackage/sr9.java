package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class sr9 implements ht9 {
    public final c87 a;
    public final nm0 b;
    public final fs9 c;

    public sr9(fs9 fs9Var, c87 c87Var, nm0 nm0Var) {
        this.c = fs9Var;
        this.a = c87Var;
        this.b = nm0Var;
    }

    @Override
    public final void a() {
        c87 c87Var = this.a;
        c87Var.a = (byte) 3;
        fs9 fs9Var = this.c;
        fs9Var.k4.remove(c87Var);
        fs9Var.A4(this.b, c87Var);
        fs9Var.s3.onContentChanged();
    }

    @Override
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            c87 c87Var = this.a;
            c87Var.j = i;
            c87Var.k = i2;
        }
        View L1 = this.c.L1(this.b);
        if (L1 instanceof ct9) {
            L1.requestLayout();
            L1.invalidate();
        }
    }

    @Override
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        c87 c87Var = this.a;
        c87Var.g = photo;
        c87Var.a = (byte) 2;
        TLRPC.PhotoSize y = pg4.y(photo.sizes, nm.b1(false), false, null, false);
        if (y != null && (i = y.w) > 0 && (i2 = y.h) > 0) {
            c87Var.j = i;
            c87Var.k = i2;
        }
        nm0 nm0Var = this.b;
        TL_iv.PageBlock S3 = fs9.S3(nm0Var, c87Var);
        if (S3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) S3).photo_id = photo.id;
        }
        fs9 fs9Var = this.c;
        fs9Var.k4.remove(c87Var);
        fs9Var.x4(nm0Var);
        fs9Var.s3.onContentChanged();
    }

    @Override
    public final void d(TLRPC.Document document) {
        c87 c87Var = this.a;
        c87Var.h = document;
        c87Var.a = (byte) 2;
        nm0 nm0Var = this.b;
        TL_iv.PageBlock S3 = fs9.S3(nm0Var, c87Var);
        if (S3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) S3).video_id = document.id;
        }
        fs9 fs9Var = this.c;
        fs9Var.k4.remove(c87Var);
        fs9Var.x4(nm0Var);
        fs9Var.s3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        nm0 nm0Var = this.b;
        fs9 fs9Var = this.c;
        View L1 = fs9Var.L1(nm0Var);
        if (L1 instanceof ct9) {
            L1.requestLayout();
            L1.invalidate();
        }
        fs9Var.s3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }
}
