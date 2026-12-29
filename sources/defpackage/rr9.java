package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class rr9 implements ht9 {
    public final c87 a;
    public final nm0 b;
    public final fs9 c;

    public rr9(fs9 fs9Var, c87 c87Var, nm0 nm0Var) {
        this.c = fs9Var;
        this.a = c87Var;
        this.b = nm0Var;
    }

    @Override
    public final void a() {
        c87 c87Var = this.a;
        c87Var.a = (byte) 3;
        fs9 fs9Var = this.c;
        fs9Var.k4.remove(c87Var);
        ArrayList arrayList = fs9Var.w3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            fs9Var.j3.O(true);
        }
        fs9Var.s3.onContentChanged();
    }

    @Override
    public final void f(TLRPC.Document document) {
        c87 c87Var = this.a;
        c87Var.h = document;
        c87Var.i = document;
        c87Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        fs9 fs9Var = this.c;
        fs9Var.k4.remove(c87Var);
        fs9Var.j3.O(false);
        fs9Var.s3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        nm0 nm0Var = this.b;
        fs9 fs9Var = this.c;
        View L1 = fs9Var.L1(nm0Var);
        if (L1 instanceof so9) {
            ((so9) L1).o(false);
            L1.invalidate();
        }
        fs9Var.s3.onContentChanged();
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
