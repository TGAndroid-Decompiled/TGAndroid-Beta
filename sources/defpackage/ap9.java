package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class ap9 implements qq9 {
    public final e57 a;
    public final ql0 b;
    public final op9 c;

    public ap9(op9 op9Var, e57 e57Var, ql0 ql0Var) {
        this.c = op9Var;
        this.a = e57Var;
        this.b = ql0Var;
    }

    @Override
    public final void a() {
        e57 e57Var = this.a;
        e57Var.a = (byte) 3;
        op9 op9Var = this.c;
        op9Var.i4.remove(e57Var);
        ArrayList arrayList = op9Var.u3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            op9Var.h3.O(true);
        }
        op9Var.q3.onContentChanged();
    }

    @Override
    public final void f(TLRPC.Document document) {
        e57 e57Var = this.a;
        e57Var.h = document;
        e57Var.i = document;
        e57Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        op9 op9Var = this.c;
        op9Var.i4.remove(e57Var);
        op9Var.h3.O(false);
        op9Var.q3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        ql0 ql0Var = this.b;
        op9 op9Var = this.c;
        View J1 = op9Var.J1(ql0Var);
        if (J1 instanceof zl9) {
            ((zl9) J1).o(false);
            J1.invalidate();
        }
        op9Var.q3.onContentChanged();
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
