package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class uk9 implements jm9 {
    public final n27 a;
    public final ml0 b;
    public final hl9 c;

    public uk9(hl9 hl9Var, n27 n27Var, ml0 ml0Var) {
        this.c = hl9Var;
        this.a = n27Var;
        this.b = ml0Var;
    }

    @Override
    public final void a() {
        n27 n27Var = this.a;
        n27Var.a = (byte) 3;
        hl9 hl9Var = this.c;
        hl9Var.h4.remove(n27Var);
        hl9Var.t4(this.b, n27Var);
        hl9Var.p3.onContentChanged();
    }

    @Override
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            n27 n27Var = this.a;
            n27Var.j = i;
            n27Var.k = i2;
        }
        View E1 = this.c.E1(this.b);
        if (E1 instanceof em9) {
            E1.requestLayout();
            E1.invalidate();
        }
    }

    @Override
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        n27 n27Var = this.a;
        n27Var.g = photo;
        n27Var.a = (byte) 2;
        TLRPC.PhotoSize w = ad4.w(photo.sizes, hm.Y0(false), false, null, false);
        if (w != null && (i = w.w) > 0 && (i2 = w.h) > 0) {
            n27Var.j = i;
            n27Var.k = i2;
        }
        ml0 ml0Var = this.b;
        TL_iv.PageBlock L3 = hl9.L3(ml0Var, n27Var);
        if (L3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) L3).photo_id = photo.id;
        }
        hl9 hl9Var = this.c;
        hl9Var.h4.remove(n27Var);
        hl9Var.q4(ml0Var);
        hl9Var.p3.onContentChanged();
    }

    @Override
    public final void d(TLRPC.Document document) {
        n27 n27Var = this.a;
        n27Var.h = document;
        n27Var.a = (byte) 2;
        ml0 ml0Var = this.b;
        TL_iv.PageBlock L3 = hl9.L3(ml0Var, n27Var);
        if (L3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) L3).video_id = document.id;
        }
        hl9 hl9Var = this.c;
        hl9Var.h4.remove(n27Var);
        hl9Var.q4(ml0Var);
        hl9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        ml0 ml0Var = this.b;
        hl9 hl9Var = this.c;
        View E1 = hl9Var.E1(ml0Var);
        if (E1 instanceof em9) {
            E1.requestLayout();
            E1.invalidate();
        }
        hl9Var.p3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }
}
