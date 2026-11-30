package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class ql9 implements gn9 {
    public final v27 a;
    public final mk0 b;
    public final em9 c;

    public ql9(em9 em9Var, v27 v27Var, mk0 mk0Var) {
        this.c = em9Var;
        this.a = v27Var;
        this.b = mk0Var;
    }

    @Override
    public final void a() {
        v27 v27Var = this.a;
        v27Var.a = (byte) 3;
        em9 em9Var = this.c;
        em9Var.h4.remove(v27Var);
        ArrayList arrayList = em9Var.t3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            em9Var.g3.O(true);
        }
        em9Var.p3.onContentChanged();
    }

    @Override
    public final void f(TLRPC.Document document) {
        v27 v27Var = this.a;
        v27Var.h = document;
        v27Var.i = document;
        v27Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        em9 em9Var = this.c;
        em9Var.h4.remove(v27Var);
        em9Var.g3.O(false);
        em9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        mk0 mk0Var = this.b;
        em9 em9Var = this.c;
        View F1 = em9Var.F1(mk0Var);
        if (F1 instanceof oi9) {
            ((oi9) F1).o(false);
            F1.invalidate();
        }
        em9Var.p3.onContentChanged();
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
