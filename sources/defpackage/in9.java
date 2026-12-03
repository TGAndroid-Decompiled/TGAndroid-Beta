package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class in9 implements ap9 {
    public final m47 a;
    public final jl0 b;
    public final String c;
    public final xn9 d;

    public in9(xn9 xn9Var, m47 m47Var, jl0 jl0Var, String str) {
        this.d = xn9Var;
        this.a = m47Var;
        this.b = jl0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        m47 m47Var = this.a;
        m47Var.a = (byte) 3;
        xn9 xn9Var = this.d;
        xn9Var.h4.remove(m47Var);
        xn9Var.t3.remove(this.b);
        xn9Var.g3.O(true);
        xn9Var.p3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        xn9 xn9Var = this.d;
        pe4.H(xn9Var.n3).g0(str, document);
        m47 m47Var = this.a;
        m47Var.h = document;
        m47Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        xn9Var.h4.remove(m47Var);
        xn9Var.g3.O(false);
        xn9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        jl0 jl0Var = this.b;
        xn9 xn9Var = this.d;
        View J1 = xn9Var.J1(jl0Var);
        if (J1 instanceof gl9) {
            gl9 gl9Var = (gl9) J1;
            gl9Var.g(gl9Var.i());
            gl9Var.l();
            gl9Var.n(false);
            gl9Var.requestLayout();
            gl9Var.invalidate();
        }
        xn9Var.p3.onContentChanged();
    }

    @Override
    public final void c(TLRPC.Photo photo) {
    }

    @Override
    public final void d(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }

    @Override
    public final void b(int i, int i2) {
    }
}
