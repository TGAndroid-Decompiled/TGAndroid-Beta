package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class pl9 implements gn9 {
    public final v27 a;
    public final mk0 b;
    public final String c;
    public final em9 d;

    public pl9(em9 em9Var, v27 v27Var, mk0 mk0Var, String str) {
        this.d = em9Var;
        this.a = v27Var;
        this.b = mk0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        v27 v27Var = this.a;
        v27Var.a = (byte) 3;
        em9 em9Var = this.d;
        em9Var.h4.remove(v27Var);
        em9Var.t3.remove(this.b);
        em9Var.g3.O(true);
        em9Var.p3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        em9 em9Var = this.d;
        zc4.H(em9Var.n3).f0(str, document);
        v27 v27Var = this.a;
        v27Var.h = document;
        v27Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        em9Var.h4.remove(v27Var);
        em9Var.g3.O(false);
        em9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        mk0 mk0Var = this.b;
        em9 em9Var = this.d;
        View F1 = em9Var.F1(mk0Var);
        if (F1 instanceof nj9) {
            nj9 nj9Var = (nj9) F1;
            nj9Var.g(nj9Var.i());
            nj9Var.m();
            nj9Var.n(false);
            nj9Var.requestLayout();
            nj9Var.invalidate();
        }
        em9Var.p3.onContentChanged();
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
