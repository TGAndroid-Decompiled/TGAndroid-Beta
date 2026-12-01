package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class tm9 implements lo9 {
    public final t37 a;
    public final xk0 b;
    public final String c;
    public final in9 d;

    public tm9(in9 in9Var, t37 t37Var, xk0 xk0Var, String str) {
        this.d = in9Var;
        this.a = t37Var;
        this.b = xk0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        t37 t37Var = this.a;
        t37Var.a = (byte) 3;
        in9 in9Var = this.d;
        in9Var.h4.remove(t37Var);
        in9Var.t3.remove(this.b);
        in9Var.g3.O(true);
        in9Var.p3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        in9 in9Var = this.d;
        ud4.H(in9Var.n3).g0(str, document);
        t37 t37Var = this.a;
        t37Var.h = document;
        t37Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        in9Var.h4.remove(t37Var);
        in9Var.g3.O(false);
        in9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        xk0 xk0Var = this.b;
        in9 in9Var = this.d;
        View I1 = in9Var.I1(xk0Var);
        if (I1 instanceof rk9) {
            rk9 rk9Var = (rk9) I1;
            rk9Var.g(rk9Var.i());
            rk9Var.m();
            rk9Var.n(false);
            rk9Var.requestLayout();
            rk9Var.invalidate();
        }
        in9Var.p3.onContentChanged();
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
