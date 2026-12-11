package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class np9 implements er9 {
    public final w57 a;
    public final wl0 b;
    public final cq9 c;

    public np9(cq9 cq9Var, w57 w57Var, wl0 wl0Var) {
        this.c = cq9Var;
        this.a = w57Var;
        this.b = wl0Var;
    }

    @Override
    public final void a() {
        w57 w57Var = this.a;
        w57Var.a = (byte) 3;
        cq9 cq9Var = this.c;
        cq9Var.i4.remove(w57Var);
        ArrayList arrayList = cq9Var.u3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            cq9Var.h3.O(true);
        }
        cq9Var.q3.onContentChanged();
    }

    @Override
    public final void f(TLRPC.Document document) {
        w57 w57Var = this.a;
        w57Var.h = document;
        w57Var.i = document;
        w57Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        cq9 cq9Var = this.c;
        cq9Var.i4.remove(w57Var);
        cq9Var.h3.O(false);
        cq9Var.q3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        wl0 wl0Var = this.b;
        cq9 cq9Var = this.c;
        View J1 = cq9Var.J1(wl0Var);
        if (J1 instanceof lm9) {
            ((lm9) J1).o(false);
            J1.invalidate();
        }
        cq9Var.q3.onContentChanged();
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
