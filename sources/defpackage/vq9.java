package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class vq9 implements ls9 {
    public final u67 a;
    public final wl0 b;
    public final jr9 c;

    public vq9(jr9 jr9Var, u67 u67Var, wl0 wl0Var) {
        this.c = jr9Var;
        this.a = u67Var;
        this.b = wl0Var;
    }

    @Override
    public final void a() {
        u67 u67Var = this.a;
        u67Var.a = (byte) 3;
        jr9 jr9Var = this.c;
        jr9Var.i4.remove(u67Var);
        ArrayList arrayList = jr9Var.u3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            jr9Var.h3.O(true);
        }
        jr9Var.q3.onContentChanged();
    }

    @Override
    public final void f(TLRPC.Document document) {
        u67 u67Var = this.a;
        u67Var.h = document;
        u67Var.i = document;
        u67Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        jr9 jr9Var = this.c;
        jr9Var.i4.remove(u67Var);
        jr9Var.h3.O(false);
        jr9Var.q3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        wl0 wl0Var = this.b;
        jr9 jr9Var = this.c;
        View J1 = jr9Var.J1(wl0Var);
        if (J1 instanceof sn9) {
            ((sn9) J1).o(false);
            J1.invalidate();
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
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void b(int i, int i2) {
    }
}
