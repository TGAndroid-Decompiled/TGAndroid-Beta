package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class fz9 implements w0a {
    public final sd7 a;
    public final jn0 b;
    public final String c;
    public final uz9 d;

    public fz9(uz9 uz9Var, sd7 sd7Var, jn0 jn0Var, String str) {
        this.d = uz9Var;
        this.a = sd7Var;
        this.b = jn0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        sd7 sd7Var = this.a;
        sd7Var.a = (byte) 3;
        uz9 uz9Var = this.d;
        uz9Var.k4.remove(sd7Var);
        uz9Var.w3.remove(this.b);
        uz9Var.j3.O(true);
        uz9Var.s3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        uz9 uz9Var = this.d;
        hk4.I(uz9Var.q3).h0(str, document);
        sd7 sd7Var = this.a;
        sd7Var.h = document;
        sd7Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        uz9Var.k4.remove(sd7Var);
        uz9Var.j3.O(false);
        uz9Var.s3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        jn0 jn0Var = this.b;
        uz9 uz9Var = this.d;
        View L1 = uz9Var.L1(jn0Var);
        if (L1 instanceof cx9) {
            cx9 cx9Var = (cx9) L1;
            cx9Var.h(cx9Var.j());
            cx9Var.l();
            cx9Var.m(false);
            cx9Var.requestLayout();
            cx9Var.invalidate();
        }
        uz9Var.s3.onContentChanged();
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
