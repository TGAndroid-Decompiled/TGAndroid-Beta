package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class kn9 implements ap9 {
    public final m47 a;
    public final jl0 b;
    public final xn9 c;

    public kn9(xn9 xn9Var, m47 m47Var, jl0 jl0Var) {
        this.c = xn9Var;
        this.a = m47Var;
        this.b = jl0Var;
    }

    @Override
    public final void a() {
        m47 m47Var = this.a;
        m47Var.a = (byte) 3;
        xn9 xn9Var = this.c;
        xn9Var.h4.remove(m47Var);
        xn9Var.y4(this.b, m47Var);
        xn9Var.p3.onContentChanged();
    }

    @Override
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            m47 m47Var = this.a;
            m47Var.j = i;
            m47Var.k = i2;
        }
        View J1 = this.c.J1(this.b);
        if (J1 instanceof uo9) {
            J1.requestLayout();
            J1.invalidate();
        }
    }

    @Override
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        m47 m47Var = this.a;
        m47Var.g = photo;
        m47Var.a = (byte) 2;
        TLRPC.PhotoSize x = pe4.x(photo.sizes, ol.Z0(false), false, null, false);
        if (x != null && (i = x.w) > 0 && (i2 = x.h) > 0) {
            m47Var.j = i;
            m47Var.k = i2;
        }
        jl0 jl0Var = this.b;
        TL_iv.PageBlock Q3 = xn9.Q3(jl0Var, m47Var);
        if (Q3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) Q3).photo_id = photo.id;
        }
        xn9 xn9Var = this.c;
        xn9Var.h4.remove(m47Var);
        xn9Var.v4(jl0Var);
        xn9Var.p3.onContentChanged();
    }

    @Override
    public final void d(TLRPC.Document document) {
        m47 m47Var = this.a;
        m47Var.h = document;
        m47Var.a = (byte) 2;
        jl0 jl0Var = this.b;
        TL_iv.PageBlock Q3 = xn9.Q3(jl0Var, m47Var);
        if (Q3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) Q3).video_id = document.id;
        }
        xn9 xn9Var = this.c;
        xn9Var.h4.remove(m47Var);
        xn9Var.v4(jl0Var);
        xn9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        jl0 jl0Var = this.b;
        xn9 xn9Var = this.c;
        View J1 = xn9Var.J1(jl0Var);
        if (J1 instanceof uo9) {
            J1.requestLayout();
            J1.invalidate();
        }
        xn9Var.p3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }
}
