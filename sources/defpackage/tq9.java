package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class tq9 implements is9 {
    public final r67 a;
    public final wl0 b;
    public final gr9 c;

    public tq9(gr9 gr9Var, r67 r67Var, wl0 wl0Var) {
        this.c = gr9Var;
        this.a = r67Var;
        this.b = wl0Var;
    }

    @Override
    public final void a() {
        r67 r67Var = this.a;
        r67Var.a = (byte) 3;
        gr9 gr9Var = this.c;
        gr9Var.i4.remove(r67Var);
        gr9Var.y4(this.b, r67Var);
        gr9Var.q3.onContentChanged();
    }

    @Override
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            r67 r67Var = this.a;
            r67Var.j = i;
            r67Var.k = i2;
        }
        View J1 = this.c.J1(this.b);
        if (J1 instanceof ds9) {
            J1.requestLayout();
            J1.invalidate();
        }
    }

    @Override
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        r67 r67Var = this.a;
        r67Var.g = photo;
        r67Var.a = (byte) 2;
        TLRPC.PhotoSize x = uf4.x(photo.sizes, bm.a1(false), false, null, false);
        if (x != null && (i = x.w) > 0 && (i2 = x.h) > 0) {
            r67Var.j = i;
            r67Var.k = i2;
        }
        wl0 wl0Var = this.b;
        TL_iv.PageBlock Q3 = gr9.Q3(wl0Var, r67Var);
        if (Q3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) Q3).photo_id = photo.id;
        }
        gr9 gr9Var = this.c;
        gr9Var.i4.remove(r67Var);
        gr9Var.v4(wl0Var);
        gr9Var.q3.onContentChanged();
    }

    @Override
    public final void d(TLRPC.Document document) {
        r67 r67Var = this.a;
        r67Var.h = document;
        r67Var.a = (byte) 2;
        wl0 wl0Var = this.b;
        TL_iv.PageBlock Q3 = gr9.Q3(wl0Var, r67Var);
        if (Q3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) Q3).video_id = document.id;
        }
        gr9 gr9Var = this.c;
        gr9Var.i4.remove(r67Var);
        gr9Var.v4(wl0Var);
        gr9Var.q3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        wl0 wl0Var = this.b;
        gr9 gr9Var = this.c;
        View J1 = gr9Var.J1(wl0Var);
        if (J1 instanceof ds9) {
            J1.requestLayout();
            J1.invalidate();
        }
        gr9Var.q3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }
}
