package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class ik9 implements zl9 {
    public final t17 a;
    public final mk0 b;
    public final String c;
    public final xk9 d;

    public ik9(xk9 xk9Var, t17 t17Var, mk0 mk0Var, String str) {
        this.d = xk9Var;
        this.a = t17Var;
        this.b = mk0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        t17 t17Var = this.a;
        t17Var.a = (byte) 3;
        xk9 xk9Var = this.d;
        xk9Var.h4.remove(t17Var);
        xk9Var.t3.remove(this.b);
        xk9Var.g3.O(true);
        xk9Var.p3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        xk9 xk9Var = this.d;
        tc4.H(xk9Var.n3).f0(str, document);
        t17 t17Var = this.a;
        t17Var.h = document;
        t17Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        xk9Var.h4.remove(t17Var);
        xk9Var.g3.O(false);
        xk9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        mk0 mk0Var = this.b;
        xk9 xk9Var = this.d;
        View F1 = xk9Var.F1(mk0Var);
        if (F1 instanceof gi9) {
            gi9 gi9Var = (gi9) F1;
            gi9Var.g(gi9Var.h());
            gi9Var.m();
            gi9Var.n(false);
            gi9Var.requestLayout();
            gi9Var.invalidate();
        }
        xk9Var.p3.onContentChanged();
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
