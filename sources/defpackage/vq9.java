package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class vq9 implements ms9 {
    public final v67 a;
    public final wl0 b;
    public final String c;
    public final kr9 d;

    public vq9(kr9 kr9Var, v67 v67Var, wl0 wl0Var, String str) {
        this.d = kr9Var;
        this.a = v67Var;
        this.b = wl0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        v67 v67Var = this.a;
        v67Var.a = (byte) 3;
        kr9 kr9Var = this.d;
        kr9Var.i4.remove(v67Var);
        kr9Var.u3.remove(this.b);
        kr9Var.h3.O(true);
        kr9Var.q3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        kr9 kr9Var = this.d;
        xf4.H(kr9Var.o3).g0(str, document);
        v67 v67Var = this.a;
        v67Var.h = document;
        v67Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        kr9Var.i4.remove(v67Var);
        kr9Var.h3.O(false);
        kr9Var.q3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        wl0 wl0Var = this.b;
        kr9 kr9Var = this.d;
        View J1 = kr9Var.J1(wl0Var);
        if (J1 instanceof so9) {
            so9 so9Var = (so9) J1;
            so9Var.g(so9Var.h());
            so9Var.l();
            so9Var.n(false);
            so9Var.requestLayout();
            so9Var.invalidate();
        }
        kr9Var.q3.onContentChanged();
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
