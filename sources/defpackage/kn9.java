package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class kn9 implements bp9 {
    public final n47 a;
    public final jl0 b;
    public final yn9 c;

    public kn9(yn9 yn9Var, n47 n47Var, jl0 jl0Var) {
        this.c = yn9Var;
        this.a = n47Var;
        this.b = jl0Var;
    }

    @Override
    public final void a() {
        n47 n47Var = this.a;
        n47Var.a = (byte) 3;
        yn9 yn9Var = this.c;
        yn9Var.h4.remove(n47Var);
        ArrayList arrayList = yn9Var.t3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            yn9Var.g3.O(true);
        }
        yn9Var.p3.onContentChanged();
    }

    @Override
    public final void f(TLRPC.Document document) {
        n47 n47Var = this.a;
        n47Var.h = document;
        n47Var.i = document;
        n47Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        yn9 yn9Var = this.c;
        yn9Var.h4.remove(n47Var);
        yn9Var.g3.O(false);
        yn9Var.p3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        jl0 jl0Var = this.b;
        yn9 yn9Var = this.c;
        View J1 = yn9Var.J1(jl0Var);
        if (J1 instanceof ik9) {
            ((ik9) J1).o(false);
            J1.invalidate();
        }
        yn9Var.p3.onContentChanged();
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
