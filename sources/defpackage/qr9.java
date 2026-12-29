package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class qr9 implements ht9 {
    public final c87 a;
    public final nm0 b;
    public final String c;
    public final fs9 d;

    public qr9(fs9 fs9Var, c87 c87Var, nm0 nm0Var, String str) {
        this.d = fs9Var;
        this.a = c87Var;
        this.b = nm0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        c87 c87Var = this.a;
        c87Var.a = (byte) 3;
        fs9 fs9Var = this.d;
        fs9Var.k4.remove(c87Var);
        fs9Var.w3.remove(this.b);
        fs9Var.j3.O(true);
        fs9Var.s3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        fs9 fs9Var = this.d;
        pg4.I(fs9Var.q3).h0(str, document);
        c87 c87Var = this.a;
        c87Var.h = document;
        c87Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        fs9Var.k4.remove(c87Var);
        fs9Var.j3.O(false);
        fs9Var.s3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        nm0 nm0Var = this.b;
        fs9 fs9Var = this.d;
        View L1 = fs9Var.L1(nm0Var);
        if (L1 instanceof qp9) {
            qp9 qp9Var = (qp9) L1;
            qp9Var.g(qp9Var.i());
            qp9Var.l();
            qp9Var.m(false);
            qp9Var.requestLayout();
            qp9Var.invalidate();
        }
        fs9Var.s3.onContentChanged();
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
