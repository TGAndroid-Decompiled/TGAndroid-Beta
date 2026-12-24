package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class mz9 implements d1a {
    public final ae7 a;
    public final nn0 b;
    public final String c;
    public final b0a d;

    public mz9(b0a b0aVar, ae7 ae7Var, nn0 nn0Var, String str) {
        this.d = b0aVar;
        this.a = ae7Var;
        this.b = nn0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        ae7 ae7Var = this.a;
        ae7Var.a = (byte) 3;
        b0a b0aVar = this.d;
        b0aVar.k4.remove(ae7Var);
        b0aVar.w3.remove(this.b);
        b0aVar.j3.O(true);
        b0aVar.s3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        b0a b0aVar = this.d;
        ok4.I(b0aVar.q3).h0(str, document);
        ae7 ae7Var = this.a;
        ae7Var.h = document;
        ae7Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        b0aVar.k4.remove(ae7Var);
        b0aVar.j3.O(false);
        b0aVar.s3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        nn0 nn0Var = this.b;
        b0a b0aVar = this.d;
        View K1 = b0aVar.K1(nn0Var);
        if (K1 instanceof jx9) {
            jx9 jx9Var = (jx9) K1;
            jx9Var.h(jx9Var.j());
            jx9Var.l();
            jx9Var.m(false);
            jx9Var.requestLayout();
            jx9Var.invalidate();
        }
        b0aVar.s3.onContentChanged();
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
