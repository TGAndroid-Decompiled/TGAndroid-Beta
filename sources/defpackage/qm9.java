package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class qm9 implements go9 {
    public final t37 a;
    public final xk0 b;
    public final en9 c;

    public qm9(en9 en9Var, t37 t37Var, xk0 xk0Var) {
        this.c = en9Var;
        this.a = t37Var;
        this.b = xk0Var;
    }

    @Override
    public final void a() {
        t37 t37Var = this.a;
        t37Var.a = (byte) 3;
        en9 en9Var = this.c;
        en9Var.h4.remove(t37Var);
        ArrayList arrayList = en9Var.t3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            en9Var.g3.O(true);
        }
        en9Var.p3.onContentChanged();
    }

    @Override
    public final void f(TLRPC.Document document) {
        t37 t37Var = this.a;
        t37Var.h = document;
        t37Var.i = document;
        t37Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        en9 en9Var = this.c;
        en9Var.h4.remove(t37Var);
        en9Var.g3.O(false);
        en9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        xk0 xk0Var = this.b;
        en9 en9Var = this.c;
        View I1 = en9Var.I1(xk0Var);
        if (I1 instanceof pj9) {
            ((pj9) I1).o(false);
            I1.invalidate();
        }
        en9Var.p3.onContentChanged();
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
