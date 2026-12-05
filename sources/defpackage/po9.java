package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class po9 implements fq9 {
    public final y47 a;
    public final kl0 b;
    public final dp9 c;

    public po9(dp9 dp9Var, y47 y47Var, kl0 kl0Var) {
        this.c = dp9Var;
        this.a = y47Var;
        this.b = kl0Var;
    }

    @Override
    public final void a() {
        y47 y47Var = this.a;
        y47Var.a = (byte) 3;
        dp9 dp9Var = this.c;
        dp9Var.h4.remove(y47Var);
        ArrayList arrayList = dp9Var.t3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            dp9Var.g3.O(true);
        }
        dp9Var.p3.onContentChanged();
    }

    @Override
    public final void f(TLRPC.Document document) {
        y47 y47Var = this.a;
        y47Var.h = document;
        y47Var.i = document;
        y47Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        dp9 dp9Var = this.c;
        dp9Var.h4.remove(y47Var);
        dp9Var.g3.O(false);
        dp9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        kl0 kl0Var = this.b;
        dp9 dp9Var = this.c;
        View I1 = dp9Var.I1(kl0Var);
        if (I1 instanceof ol9) {
            ((ol9) I1).o(false);
            I1.invalidate();
        }
        dp9Var.p3.onContentChanged();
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
