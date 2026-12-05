package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class oo9 implements fq9 {
    public final y47 a;
    public final kl0 b;
    public final String c;
    public final dp9 d;

    public oo9(dp9 dp9Var, y47 y47Var, kl0 kl0Var, String str) {
        this.d = dp9Var;
        this.a = y47Var;
        this.b = kl0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        y47 y47Var = this.a;
        y47Var.a = (byte) 3;
        dp9 dp9Var = this.d;
        dp9Var.h4.remove(y47Var);
        dp9Var.t3.remove(this.b);
        dp9Var.g3.O(true);
        dp9Var.p3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        dp9 dp9Var = this.d;
        ze4.H(dp9Var.n3).g0(str, document);
        y47 y47Var = this.a;
        y47Var.h = document;
        y47Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        dp9Var.h4.remove(y47Var);
        dp9Var.g3.O(false);
        dp9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        kl0 kl0Var = this.b;
        dp9 dp9Var = this.d;
        View I1 = dp9Var.I1(kl0Var);
        if (I1 instanceof nm9) {
            nm9 nm9Var = (nm9) I1;
            nm9Var.g(nm9Var.h());
            nm9Var.l();
            nm9Var.n(false);
            nm9Var.requestLayout();
            nm9Var.invalidate();
        }
        dp9Var.p3.onContentChanged();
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
