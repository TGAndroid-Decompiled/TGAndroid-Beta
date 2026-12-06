package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class bp9 implements qq9 {
    public final e57 a;
    public final ql0 b;
    public final op9 c;

    public bp9(op9 op9Var, e57 e57Var, ql0 ql0Var) {
        this.c = op9Var;
        this.a = e57Var;
        this.b = ql0Var;
    }

    @Override
    public final void a() {
        e57 e57Var = this.a;
        e57Var.a = (byte) 3;
        op9 op9Var = this.c;
        op9Var.i4.remove(e57Var);
        op9Var.y4(this.b, e57Var);
        op9Var.q3.onContentChanged();
    }

    @Override
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            e57 e57Var = this.a;
            e57Var.j = i;
            e57Var.k = i2;
        }
        View J1 = this.c.J1(this.b);
        if (J1 instanceof lq9) {
            J1.requestLayout();
            J1.invalidate();
        }
    }

    @Override
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        e57 e57Var = this.a;
        e57Var.g = photo;
        e57Var.a = (byte) 2;
        TLRPC.PhotoSize x = df4.x(photo.sizes, ul.Z0(false), false, null, false);
        if (x != null && (i = x.w) > 0 && (i2 = x.h) > 0) {
            e57Var.j = i;
            e57Var.k = i2;
        }
        ql0 ql0Var = this.b;
        TL_iv.PageBlock Q3 = op9.Q3(ql0Var, e57Var);
        if (Q3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) Q3).photo_id = photo.id;
        }
        op9 op9Var = this.c;
        op9Var.i4.remove(e57Var);
        op9Var.v4(ql0Var);
        op9Var.q3.onContentChanged();
    }

    @Override
    public final void d(TLRPC.Document document) {
        e57 e57Var = this.a;
        e57Var.h = document;
        e57Var.a = (byte) 2;
        ql0 ql0Var = this.b;
        TL_iv.PageBlock Q3 = op9.Q3(ql0Var, e57Var);
        if (Q3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) Q3).video_id = document.id;
        }
        op9 op9Var = this.c;
        op9Var.i4.remove(e57Var);
        op9Var.v4(ql0Var);
        op9Var.q3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        ql0 ql0Var = this.b;
        op9 op9Var = this.c;
        View J1 = op9Var.J1(ql0Var);
        if (J1 instanceof lq9) {
            J1.requestLayout();
            J1.invalidate();
        }
        op9Var.q3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }
}
