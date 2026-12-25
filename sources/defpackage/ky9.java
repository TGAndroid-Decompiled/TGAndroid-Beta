package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class ky9 implements c0a {
    public final ld7 a;
    public final mn0 b;
    public final String c;
    public final az9 d;

    public ky9(az9 az9Var, ld7 ld7Var, mn0 mn0Var, String str) {
        this.d = az9Var;
        this.a = ld7Var;
        this.b = mn0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        ld7 ld7Var = this.a;
        ld7Var.a = (byte) 3;
        az9 az9Var = this.d;
        az9Var.k4.remove(ld7Var);
        az9Var.w3.remove(this.b);
        az9Var.j3.O(true);
        az9Var.s3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        az9 az9Var = this.d;
        mk4.I(az9Var.q3).h0(str, document);
        ld7 ld7Var = this.a;
        ld7Var.h = document;
        ld7Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        az9Var.k4.remove(ld7Var);
        az9Var.j3.O(false);
        az9Var.s3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        mn0 mn0Var = this.b;
        az9 az9Var = this.d;
        View L1 = az9Var.L1(mn0Var);
        if (L1 instanceof jw9) {
            jw9 jw9Var = (jw9) L1;
            jw9Var.h(jw9Var.j());
            jw9Var.l();
            jw9Var.m(false);
            jw9Var.requestLayout();
            jw9Var.invalidate();
        }
        az9Var.s3.onContentChanged();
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
