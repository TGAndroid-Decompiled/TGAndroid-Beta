package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class pm9 implements go9 {
    public final t37 a;
    public final xk0 b;
    public final String c;
    public final en9 d;

    public pm9(en9 en9Var, t37 t37Var, xk0 xk0Var, String str) {
        this.d = en9Var;
        this.a = t37Var;
        this.b = xk0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        t37 t37Var = this.a;
        t37Var.a = (byte) 3;
        en9 en9Var = this.d;
        en9Var.h4.remove(t37Var);
        en9Var.t3.remove(this.b);
        en9Var.g3.O(true);
        en9Var.p3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        en9 en9Var = this.d;
        ud4.H(en9Var.n3).g0(str, document);
        t37 t37Var = this.a;
        t37Var.h = document;
        t37Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        en9Var.h4.remove(t37Var);
        en9Var.g3.O(false);
        en9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        xk0 xk0Var = this.b;
        en9 en9Var = this.d;
        View I1 = en9Var.I1(xk0Var);
        if (I1 instanceof nk9) {
            nk9 nk9Var = (nk9) I1;
            nk9Var.g(nk9Var.i());
            nk9Var.m();
            nk9Var.n(false);
            nk9Var.requestLayout();
            nk9Var.invalidate();
        }
        en9Var.p3.onContentChanged();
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
