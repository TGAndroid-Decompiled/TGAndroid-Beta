package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class oz9 implements d1a {
    public final ae7 a;
    public final nn0 b;
    public final b0a c;

    public oz9(b0a b0aVar, ae7 ae7Var, nn0 nn0Var) {
        this.c = b0aVar;
        this.a = ae7Var;
        this.b = nn0Var;
    }

    @Override
    public final void a() {
        ae7 ae7Var = this.a;
        ae7Var.a = (byte) 3;
        b0a b0aVar = this.c;
        b0aVar.k4.remove(ae7Var);
        b0aVar.z4(this.b, ae7Var);
        b0aVar.s3.onContentChanged();
    }

    @Override
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            ae7 ae7Var = this.a;
            ae7Var.j = i;
            ae7Var.k = i2;
        }
        View K1 = this.c.K1(this.b);
        if (K1 instanceof y0a) {
            K1.requestLayout();
            K1.invalidate();
        }
    }

    @Override
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        ae7 ae7Var = this.a;
        ae7Var.g = photo;
        ae7Var.a = (byte) 2;
        TLRPC.PhotoSize y = ok4.y(photo.sizes, cn.b1(false), false, null, false);
        if (y != null && (i = y.w) > 0 && (i2 = y.h) > 0) {
            ae7Var.j = i;
            ae7Var.k = i2;
        }
        nn0 nn0Var = this.b;
        TL_iv.PageBlock R3 = b0a.R3(nn0Var, ae7Var);
        if (R3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) R3).photo_id = photo.id;
        }
        b0a b0aVar = this.c;
        b0aVar.k4.remove(ae7Var);
        b0aVar.w4(nn0Var);
        b0aVar.s3.onContentChanged();
    }

    @Override
    public final void d(TLRPC.Document document) {
        ae7 ae7Var = this.a;
        ae7Var.h = document;
        ae7Var.a = (byte) 2;
        nn0 nn0Var = this.b;
        TL_iv.PageBlock R3 = b0a.R3(nn0Var, ae7Var);
        if (R3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) R3).video_id = document.id;
        }
        b0a b0aVar = this.c;
        b0aVar.k4.remove(ae7Var);
        b0aVar.w4(nn0Var);
        b0aVar.s3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        nn0 nn0Var = this.b;
        b0a b0aVar = this.c;
        View K1 = b0aVar.K1(nn0Var);
        if (K1 instanceof y0a) {
            K1.requestLayout();
            K1.invalidate();
        }
        b0aVar.s3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }
}
