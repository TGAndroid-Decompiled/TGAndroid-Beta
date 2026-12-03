package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class in9 implements ap9 {
    public final o47 a;
    public final kl0 b;
    public final String c;
    public final xn9 d;

    public in9(xn9 xn9Var, o47 o47Var, kl0 kl0Var, String str) {
        this.d = xn9Var;
        this.a = o47Var;
        this.b = kl0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        o47 o47Var = this.a;
        o47Var.a = (byte) 3;
        xn9 xn9Var = this.d;
        xn9Var.h4.remove(o47Var);
        xn9Var.t3.remove(this.b);
        xn9Var.g3.O(true);
        xn9Var.p3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        xn9 xn9Var = this.d;
        qe4.H(xn9Var.n3).g0(str, document);
        o47 o47Var = this.a;
        o47Var.h = document;
        o47Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        xn9Var.h4.remove(o47Var);
        xn9Var.g3.O(false);
        xn9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        kl0 kl0Var = this.b;
        xn9 xn9Var = this.d;
        View J1 = xn9Var.J1(kl0Var);
        if (J1 instanceof hl9) {
            hl9 hl9Var = (hl9) J1;
            hl9Var.g(hl9Var.i());
            hl9Var.l();
            hl9Var.n(false);
            hl9Var.requestLayout();
            hl9Var.invalidate();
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
