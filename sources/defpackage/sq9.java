package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class sq9 implements is9 {
    public final r67 a;
    public final wl0 b;
    public final gr9 c;

    public sq9(gr9 gr9Var, r67 r67Var, wl0 wl0Var) {
        this.c = gr9Var;
        this.a = r67Var;
        this.b = wl0Var;
    }

    @Override
    public final void a() {
        r67 r67Var = this.a;
        r67Var.a = (byte) 3;
        gr9 gr9Var = this.c;
        gr9Var.i4.remove(r67Var);
        ArrayList arrayList = gr9Var.u3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            gr9Var.h3.O(true);
        }
        gr9Var.q3.onContentChanged();
    }

    @Override
    public final void f(TLRPC.Document document) {
        r67 r67Var = this.a;
        r67Var.h = document;
        r67Var.i = document;
        r67Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        gr9 gr9Var = this.c;
        gr9Var.i4.remove(r67Var);
        gr9Var.h3.O(false);
        gr9Var.q3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        wl0 wl0Var = this.b;
        gr9 gr9Var = this.c;
        View J1 = gr9Var.J1(wl0Var);
        if (J1 instanceof pn9) {
            ((pn9) J1).o(false);
            J1.invalidate();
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
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void b(int i, int i2) {
    }
}
