package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class jn9 implements ap9 {
    public final o47 a;
    public final kl0 b;
    public final xn9 c;

    public jn9(xn9 xn9Var, o47 o47Var, kl0 kl0Var) {
        this.c = xn9Var;
        this.a = o47Var;
        this.b = kl0Var;
    }

    @Override
    public final void a() {
        o47 o47Var = this.a;
        o47Var.a = (byte) 3;
        xn9 xn9Var = this.c;
        xn9Var.h4.remove(o47Var);
        ArrayList arrayList = xn9Var.t3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            xn9Var.g3.O(true);
        }
        xn9Var.p3.onContentChanged();
    }

    @Override
    public final void f(TLRPC.Document document) {
        o47 o47Var = this.a;
        o47Var.h = document;
        o47Var.i = document;
        o47Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        xn9 xn9Var = this.c;
        xn9Var.h4.remove(o47Var);
        xn9Var.g3.O(false);
        xn9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        kl0 kl0Var = this.b;
        xn9 xn9Var = this.c;
        View J1 = xn9Var.J1(kl0Var);
        if (J1 instanceof ik9) {
            ((ik9) J1).o(false);
            J1.invalidate();
        }
        xn9Var.p3.onContentChanged();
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
