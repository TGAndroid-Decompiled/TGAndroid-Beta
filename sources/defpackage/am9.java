package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class am9 implements qn9 {
    public final f47 a;
    public final hm0 b;
    public final om9 c;

    public am9(om9 om9Var, f47 f47Var, hm0 hm0Var) {
        this.c = om9Var;
        this.a = f47Var;
        this.b = hm0Var;
    }

    @Override
    public final void a() {
        f47 f47Var = this.a;
        f47Var.a = (byte) 3;
        om9 om9Var = this.c;
        om9Var.k4.remove(f47Var);
        ArrayList arrayList = om9Var.w3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            om9Var.j3.O(true);
        }
        om9Var.s3.onContentChanged();
    }

    @Override
    public final void f(TLRPC.Document document) {
        f47 f47Var = this.a;
        f47Var.h = document;
        f47Var.i = document;
        f47Var.a = (byte) 2;
        wjc wjcVar = this.b.b;
        if (wjcVar instanceof zjc) {
            ((zjc) wjcVar).audio_id = document.id;
        }
        om9 om9Var = this.c;
        om9Var.k4.remove(f47Var);
        om9Var.j3.O(false);
        om9Var.s3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        hm0 hm0Var = this.b;
        om9 om9Var = this.c;
        View L1 = om9Var.L1(hm0Var);
        if (L1 instanceof fj9) {
            ((fj9) L1).o(false);
            L1.invalidate();
        }
        om9Var.s3.onContentChanged();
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
