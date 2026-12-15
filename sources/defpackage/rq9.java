package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class rq9 implements is9 {
    public final r67 a;
    public final wl0 b;
    public final String c;
    public final gr9 d;

    public rq9(gr9 gr9Var, r67 r67Var, wl0 wl0Var, String str) {
        this.d = gr9Var;
        this.a = r67Var;
        this.b = wl0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        r67 r67Var = this.a;
        r67Var.a = (byte) 3;
        gr9 gr9Var = this.d;
        gr9Var.i4.remove(r67Var);
        gr9Var.u3.remove(this.b);
        gr9Var.h3.O(true);
        gr9Var.q3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        gr9 gr9Var = this.d;
        uf4.H(gr9Var.o3).g0(str, document);
        r67 r67Var = this.a;
        r67Var.h = document;
        r67Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        gr9Var.i4.remove(r67Var);
        gr9Var.h3.O(false);
        gr9Var.q3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        wl0 wl0Var = this.b;
        gr9 gr9Var = this.d;
        View J1 = gr9Var.J1(wl0Var);
        if (J1 instanceof oo9) {
            oo9 oo9Var = (oo9) J1;
            oo9Var.g(oo9Var.h());
            oo9Var.l();
            oo9Var.n(false);
            oo9Var.requestLayout();
            oo9Var.invalidate();
        }
        gr9Var.q3.onContentChanged();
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
