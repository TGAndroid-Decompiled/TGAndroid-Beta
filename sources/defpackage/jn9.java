package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class jn9 implements bp9 {
    public final n47 a;
    public final jl0 b;
    public final String c;
    public final yn9 d;

    public jn9(yn9 yn9Var, n47 n47Var, jl0 jl0Var, String str) {
        this.d = yn9Var;
        this.a = n47Var;
        this.b = jl0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        n47 n47Var = this.a;
        n47Var.a = (byte) 3;
        yn9 yn9Var = this.d;
        yn9Var.h4.remove(n47Var);
        yn9Var.t3.remove(this.b);
        yn9Var.g3.O(true);
        yn9Var.p3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        yn9 yn9Var = this.d;
        qe4.H(yn9Var.n3).g0(str, document);
        n47 n47Var = this.a;
        n47Var.h = document;
        n47Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        yn9Var.h4.remove(n47Var);
        yn9Var.g3.O(false);
        yn9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        jl0 jl0Var = this.b;
        yn9 yn9Var = this.d;
        View J1 = yn9Var.J1(jl0Var);
        if (J1 instanceof hl9) {
            hl9 hl9Var = (hl9) J1;
            hl9Var.g(hl9Var.i());
            hl9Var.l();
            hl9Var.n(false);
            hl9Var.requestLayout();
            hl9Var.invalidate();
        }
        yn9Var.p3.onContentChanged();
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
