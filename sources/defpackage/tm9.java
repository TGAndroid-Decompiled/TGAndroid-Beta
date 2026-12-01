package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class tm9 implements jo9 {
    public final u37 a;
    public final xk0 b;
    public final hn9 c;

    public tm9(hn9 hn9Var, u37 u37Var, xk0 xk0Var) {
        this.c = hn9Var;
        this.a = u37Var;
        this.b = xk0Var;
    }

    @Override
    public final void a() {
        u37 u37Var = this.a;
        u37Var.a = (byte) 3;
        hn9 hn9Var = this.c;
        hn9Var.h4.remove(u37Var);
        ArrayList arrayList = hn9Var.t3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            hn9Var.g3.O(true);
        }
        hn9Var.p3.onContentChanged();
    }

    @Override
    public final void f(TLRPC.Document document) {
        u37 u37Var = this.a;
        u37Var.h = document;
        u37Var.i = document;
        u37Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        hn9 hn9Var = this.c;
        hn9Var.h4.remove(u37Var);
        hn9Var.g3.O(false);
        hn9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        xk0 xk0Var = this.b;
        hn9 hn9Var = this.c;
        View I1 = hn9Var.I1(xk0Var);
        if (I1 instanceof sj9) {
            ((sj9) I1).o(false);
            I1.invalidate();
        }
        hn9Var.p3.onContentChanged();
    }

    @Override
    public final void c(TLRPC.Photo photo) {
    }

    @Override
    public final void d(TLRPC.Document document) {
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void b(int i, int i2) {
    }
}
