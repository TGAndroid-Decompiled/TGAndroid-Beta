package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class ly9 implements c0a {
    public final ld7 a;
    public final mn0 b;
    public final az9 c;

    public ly9(az9 az9Var, ld7 ld7Var, mn0 mn0Var) {
        this.c = az9Var;
        this.a = ld7Var;
        this.b = mn0Var;
    }

    @Override
    public final void a() {
        ld7 ld7Var = this.a;
        ld7Var.a = (byte) 3;
        az9 az9Var = this.c;
        az9Var.k4.remove(ld7Var);
        ArrayList arrayList = az9Var.w3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            az9Var.j3.O(true);
        }
        az9Var.s3.onContentChanged();
    }

    @Override
    public final void f(TLRPC.Document document) {
        ld7 ld7Var = this.a;
        ld7Var.h = document;
        ld7Var.i = document;
        ld7Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        az9 az9Var = this.c;
        az9Var.k4.remove(ld7Var);
        az9Var.j3.O(false);
        az9Var.s3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        mn0 mn0Var = this.b;
        az9 az9Var = this.c;
        View L1 = az9Var.L1(mn0Var);
        if (L1 instanceof kv9) {
            ((kv9) L1).o(false);
            L1.invalidate();
        }
        az9Var.s3.onContentChanged();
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
