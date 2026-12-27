package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class gz9 implements w0a {
    public final sd7 a;
    public final jn0 b;
    public final uz9 c;

    public gz9(uz9 uz9Var, sd7 sd7Var, jn0 jn0Var) {
        this.c = uz9Var;
        this.a = sd7Var;
        this.b = jn0Var;
    }

    @Override
    public final void a() {
        sd7 sd7Var = this.a;
        sd7Var.a = (byte) 3;
        uz9 uz9Var = this.c;
        uz9Var.k4.remove(sd7Var);
        ArrayList arrayList = uz9Var.w3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            uz9Var.j3.O(true);
        }
        uz9Var.s3.onContentChanged();
    }

    @Override
    public final void f(TLRPC.Document document) {
        sd7 sd7Var = this.a;
        sd7Var.h = document;
        sd7Var.i = document;
        sd7Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        uz9 uz9Var = this.c;
        uz9Var.k4.remove(sd7Var);
        uz9Var.j3.O(false);
        uz9Var.s3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        jn0 jn0Var = this.b;
        uz9 uz9Var = this.c;
        View L1 = uz9Var.L1(jn0Var);
        if (L1 instanceof ew9) {
            ((ew9) L1).o(false);
            L1.invalidate();
        }
        uz9Var.s3.onContentChanged();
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
