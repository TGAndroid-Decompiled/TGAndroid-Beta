package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class nz9 implements d1a {
    public final ae7 a;
    public final nn0 b;
    public final b0a c;

    public nz9(b0a b0aVar, ae7 ae7Var, nn0 nn0Var) {
        this.c = b0aVar;
        this.a = ae7Var;
        this.b = nn0Var;
    }

    @Override
    public final void a() {
        ae7 ae7Var = this.a;
        ae7Var.a = (byte) 3;
        b0a b0aVar = this.c;
        b0aVar.k4.remove(ae7Var);
        ArrayList arrayList = b0aVar.w3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            b0aVar.j3.O(true);
        }
        b0aVar.s3.onContentChanged();
    }

    @Override
    public final void f(TLRPC.Document document) {
        ae7 ae7Var = this.a;
        ae7Var.h = document;
        ae7Var.i = document;
        ae7Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        b0a b0aVar = this.c;
        b0aVar.k4.remove(ae7Var);
        b0aVar.j3.O(false);
        b0aVar.s3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        nn0 nn0Var = this.b;
        b0a b0aVar = this.c;
        View K1 = b0aVar.K1(nn0Var);
        if (K1 instanceof lw9) {
            ((lw9) K1).o(false);
            K1.invalidate();
        }
        b0aVar.s3.onContentChanged();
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
