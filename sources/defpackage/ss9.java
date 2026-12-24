package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class ss9 implements ju9 {
    public final a87 a;
    public final vl0 b;
    public final String c;
    public final ht9 d;

    public ss9(ht9 ht9Var, a87 a87Var, vl0 vl0Var, String str) {
        this.d = ht9Var;
        this.a = a87Var;
        this.b = vl0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        a87 a87Var = this.a;
        a87Var.a = (byte) 3;
        ht9 ht9Var = this.d;
        ht9Var.h4.remove(a87Var);
        ht9Var.t3.remove(this.b);
        ht9Var.g3.O(true);
        ht9Var.p3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        ht9 ht9Var = this.d;
        uf4.I(ht9Var.n3).h0(str, document);
        a87 a87Var = this.a;
        a87Var.h = document;
        a87Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        ht9Var.h4.remove(a87Var);
        ht9Var.g3.O(false);
        ht9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        vl0 vl0Var = this.b;
        ht9 ht9Var = this.d;
        View K1 = ht9Var.K1(vl0Var);
        if (K1 instanceof qq9) {
            qq9 qq9Var = (qq9) K1;
            qq9Var.g(qq9Var.i());
            qq9Var.l();
            qq9Var.n(false);
            qq9Var.requestLayout();
            qq9Var.invalidate();
        }
        ht9Var.p3.onContentChanged();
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
