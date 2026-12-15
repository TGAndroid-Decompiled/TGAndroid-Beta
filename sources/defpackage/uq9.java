package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class uq9 implements ls9 {
    public final u67 a;
    public final wl0 b;
    public final String c;
    public final jr9 d;

    public uq9(jr9 jr9Var, u67 u67Var, wl0 wl0Var, String str) {
        this.d = jr9Var;
        this.a = u67Var;
        this.b = wl0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        u67 u67Var = this.a;
        u67Var.a = (byte) 3;
        jr9 jr9Var = this.d;
        jr9Var.i4.remove(u67Var);
        jr9Var.u3.remove(this.b);
        jr9Var.h3.O(true);
        jr9Var.q3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        jr9 jr9Var = this.d;
        wf4.H(jr9Var.o3).g0(str, document);
        u67 u67Var = this.a;
        u67Var.h = document;
        u67Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        jr9Var.i4.remove(u67Var);
        jr9Var.h3.O(false);
        jr9Var.q3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        wl0 wl0Var = this.b;
        jr9 jr9Var = this.d;
        View J1 = jr9Var.J1(wl0Var);
        if (J1 instanceof ro9) {
            ro9 ro9Var = (ro9) J1;
            ro9Var.g(ro9Var.h());
            ro9Var.l();
            ro9Var.n(false);
            ro9Var.requestLayout();
            ro9Var.invalidate();
        }
        jr9Var.q3.onContentChanged();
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
