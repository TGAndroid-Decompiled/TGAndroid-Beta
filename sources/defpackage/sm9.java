package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class sm9 implements jo9 {
    public final u37 a;
    public final xk0 b;
    public final String c;
    public final hn9 d;

    public sm9(hn9 hn9Var, u37 u37Var, xk0 xk0Var, String str) {
        this.d = hn9Var;
        this.a = u37Var;
        this.b = xk0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        u37 u37Var = this.a;
        u37Var.a = (byte) 3;
        hn9 hn9Var = this.d;
        hn9Var.h4.remove(u37Var);
        hn9Var.t3.remove(this.b);
        hn9Var.g3.O(true);
        hn9Var.p3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        hn9 hn9Var = this.d;
        vd4.H(hn9Var.n3).g0(str, document);
        u37 u37Var = this.a;
        u37Var.h = document;
        u37Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        hn9Var.h4.remove(u37Var);
        hn9Var.g3.O(false);
        hn9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        xk0 xk0Var = this.b;
        hn9 hn9Var = this.d;
        View I1 = hn9Var.I1(xk0Var);
        if (I1 instanceof qk9) {
            qk9 qk9Var = (qk9) I1;
            qk9Var.g(qk9Var.i());
            qk9Var.m();
            qk9Var.n(false);
            qk9Var.requestLayout();
            qk9Var.invalidate();
        }
        hn9Var.p3.onContentChanged();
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
