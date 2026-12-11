package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class pp9 implements er9 {
    public final w57 a;
    public final wl0 b;
    public final cq9 c;

    public pp9(cq9 cq9Var, w57 w57Var, wl0 wl0Var) {
        this.c = cq9Var;
        this.a = w57Var;
        this.b = wl0Var;
    }

    @Override
    public final void a() {
        w57 w57Var = this.a;
        w57Var.a = (byte) 3;
        cq9 cq9Var = this.c;
        cq9Var.i4.remove(w57Var);
        cq9Var.y4(this.b, w57Var);
        cq9Var.q3.onContentChanged();
    }

    @Override
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            w57 w57Var = this.a;
            w57Var.j = i;
            w57Var.k = i2;
        }
        View J1 = this.c.J1(this.b);
        if (J1 instanceof zq9) {
            J1.requestLayout();
            J1.invalidate();
        }
    }

    @Override
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        w57 w57Var = this.a;
        w57Var.g = photo;
        w57Var.a = (byte) 2;
        TLRPC.PhotoSize x = gf4.x(photo.sizes, am.a1(false), false, null, false);
        if (x != null && (i = x.w) > 0 && (i2 = x.h) > 0) {
            w57Var.j = i;
            w57Var.k = i2;
        }
        wl0 wl0Var = this.b;
        TL_iv.PageBlock Q3 = cq9.Q3(wl0Var, w57Var);
        if (Q3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) Q3).photo_id = photo.id;
        }
        cq9 cq9Var = this.c;
        cq9Var.i4.remove(w57Var);
        cq9Var.v4(wl0Var);
        cq9Var.q3.onContentChanged();
    }

    @Override
    public final void d(TLRPC.Document document) {
        w57 w57Var = this.a;
        w57Var.h = document;
        w57Var.a = (byte) 2;
        wl0 wl0Var = this.b;
        TL_iv.PageBlock Q3 = cq9.Q3(wl0Var, w57Var);
        if (Q3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) Q3).video_id = document.id;
        }
        cq9 cq9Var = this.c;
        cq9Var.i4.remove(w57Var);
        cq9Var.v4(wl0Var);
        cq9Var.q3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        wl0 wl0Var = this.b;
        cq9 cq9Var = this.c;
        View J1 = cq9Var.J1(wl0Var);
        if (J1 instanceof zq9) {
            J1.requestLayout();
            J1.invalidate();
        }
        cq9Var.q3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }
}
