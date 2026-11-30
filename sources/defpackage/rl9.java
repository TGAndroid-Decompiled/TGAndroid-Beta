package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class rl9 implements gn9 {
    public final v27 a;
    public final mk0 b;
    public final em9 c;

    public rl9(em9 em9Var, v27 v27Var, mk0 mk0Var) {
        this.c = em9Var;
        this.a = v27Var;
        this.b = mk0Var;
    }

    @Override
    public final void a() {
        v27 v27Var = this.a;
        v27Var.a = (byte) 3;
        em9 em9Var = this.c;
        em9Var.h4.remove(v27Var);
        em9Var.u4(this.b, v27Var);
        em9Var.p3.onContentChanged();
    }

    @Override
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            v27 v27Var = this.a;
            v27Var.j = i;
            v27Var.k = i2;
        }
        View F1 = this.c.F1(this.b);
        if (F1 instanceof bn9) {
            F1.requestLayout();
            F1.invalidate();
        }
    }

    @Override
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        v27 v27Var = this.a;
        v27Var.g = photo;
        v27Var.a = (byte) 2;
        TLRPC.PhotoSize x = zc4.x(photo.sizes, hl.Z0(false), false, null, false);
        if (x != null && (i = x.w) > 0 && (i2 = x.h) > 0) {
            v27Var.j = i;
            v27Var.k = i2;
        }
        mk0 mk0Var = this.b;
        TL_iv.PageBlock M3 = em9.M3(mk0Var, v27Var);
        if (M3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) M3).photo_id = photo.id;
        }
        em9 em9Var = this.c;
        em9Var.h4.remove(v27Var);
        em9Var.r4(mk0Var);
        em9Var.p3.onContentChanged();
    }

    @Override
    public final void d(TLRPC.Document document) {
        v27 v27Var = this.a;
        v27Var.h = document;
        v27Var.a = (byte) 2;
        mk0 mk0Var = this.b;
        TL_iv.PageBlock M3 = em9.M3(mk0Var, v27Var);
        if (M3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) M3).video_id = document.id;
        }
        em9 em9Var = this.c;
        em9Var.h4.remove(v27Var);
        em9Var.r4(mk0Var);
        em9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        mk0 mk0Var = this.b;
        em9 em9Var = this.c;
        View F1 = em9Var.F1(mk0Var);
        if (F1 instanceof bn9) {
            F1.requestLayout();
            F1.invalidate();
        }
        em9Var.p3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }
}
