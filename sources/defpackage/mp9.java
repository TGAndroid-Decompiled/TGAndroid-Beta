package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class mp9 implements er9 {
    public final w57 a;
    public final wl0 b;
    public final String c;
    public final cq9 d;

    public mp9(cq9 cq9Var, w57 w57Var, wl0 wl0Var, String str) {
        this.d = cq9Var;
        this.a = w57Var;
        this.b = wl0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        w57 w57Var = this.a;
        w57Var.a = (byte) 3;
        cq9 cq9Var = this.d;
        cq9Var.i4.remove(w57Var);
        cq9Var.u3.remove(this.b);
        cq9Var.h3.O(true);
        cq9Var.q3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        cq9 cq9Var = this.d;
        gf4.H(cq9Var.o3).g0(str, document);
        w57 w57Var = this.a;
        w57Var.h = document;
        w57Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        cq9Var.i4.remove(w57Var);
        cq9Var.h3.O(false);
        cq9Var.q3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        wl0 wl0Var = this.b;
        cq9 cq9Var = this.d;
        View J1 = cq9Var.J1(wl0Var);
        if (J1 instanceof jn9) {
            jn9 jn9Var = (jn9) J1;
            jn9Var.g(jn9Var.i());
            jn9Var.l();
            jn9Var.n(false);
            jn9Var.requestLayout();
            jn9Var.invalidate();
        }
        cq9Var.q3.onContentChanged();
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
