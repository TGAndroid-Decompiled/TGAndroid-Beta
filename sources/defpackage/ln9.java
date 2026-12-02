package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class ln9 implements bp9 {
    public final n47 a;
    public final jl0 b;
    public final yn9 c;

    public ln9(yn9 yn9Var, n47 n47Var, jl0 jl0Var) {
        this.c = yn9Var;
        this.a = n47Var;
        this.b = jl0Var;
    }

    @Override
    public final void a() {
        n47 n47Var = this.a;
        n47Var.a = (byte) 3;
        yn9 yn9Var = this.c;
        yn9Var.h4.remove(n47Var);
        yn9Var.y4(this.b, n47Var);
        yn9Var.p3.onContentChanged();
    }

    @Override
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            n47 n47Var = this.a;
            n47Var.j = i;
            n47Var.k = i2;
        }
        View J1 = this.c.J1(this.b);
        if (J1 instanceof vo9) {
            J1.requestLayout();
            J1.invalidate();
        }
    }

    @Override
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        n47 n47Var = this.a;
        n47Var.g = photo;
        n47Var.a = (byte) 2;
        TLRPC.PhotoSize x = qe4.x(photo.sizes, ol.Z0(false), false, null, false);
        if (x != null && (i = x.w) > 0 && (i2 = x.h) > 0) {
            n47Var.j = i;
            n47Var.k = i2;
        }
        jl0 jl0Var = this.b;
        TL_iv.PageBlock Q3 = yn9.Q3(jl0Var, n47Var);
        if (Q3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) Q3).photo_id = photo.id;
        }
        yn9 yn9Var = this.c;
        yn9Var.h4.remove(n47Var);
        yn9Var.v4(jl0Var);
        yn9Var.p3.onContentChanged();
    }

    @Override
    public final void d(TLRPC.Document document) {
        n47 n47Var = this.a;
        n47Var.h = document;
        n47Var.a = (byte) 2;
        jl0 jl0Var = this.b;
        TL_iv.PageBlock Q3 = yn9.Q3(jl0Var, n47Var);
        if (Q3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) Q3).video_id = document.id;
        }
        yn9 yn9Var = this.c;
        yn9Var.h4.remove(n47Var);
        yn9Var.v4(jl0Var);
        yn9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        jl0 jl0Var = this.b;
        yn9 yn9Var = this.c;
        View J1 = yn9Var.J1(jl0Var);
        if (J1 instanceof vo9) {
            J1.requestLayout();
            J1.invalidate();
        }
        yn9Var.p3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }
}
