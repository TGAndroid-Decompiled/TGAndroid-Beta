package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class up9 implements lr9 {
    public final i67 a;
    public final vl0 b;
    public final String c;
    public final jq9 d;

    public up9(jq9 jq9Var, i67 i67Var, vl0 vl0Var, String str) {
        this.d = jq9Var;
        this.a = i67Var;
        this.b = vl0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        i67 i67Var = this.a;
        i67Var.a = (byte) 3;
        jq9 jq9Var = this.d;
        jq9Var.i4.remove(i67Var);
        jq9Var.u3.remove(this.b);
        jq9Var.h3.O(true);
        jq9Var.q3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        jq9 jq9Var = this.d;
        hf4.H(jq9Var.o3).g0(str, document);
        i67 i67Var = this.a;
        i67Var.h = document;
        i67Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        jq9Var.i4.remove(i67Var);
        jq9Var.h3.O(false);
        jq9Var.q3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        vl0 vl0Var = this.b;
        jq9 jq9Var = this.d;
        View J1 = jq9Var.J1(vl0Var);
        if (J1 instanceof sn9) {
            sn9 sn9Var = (sn9) J1;
            sn9Var.g(sn9Var.i());
            sn9Var.l();
            sn9Var.n(false);
            sn9Var.requestLayout();
            sn9Var.invalidate();
        }
        jq9Var.q3.onContentChanged();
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
