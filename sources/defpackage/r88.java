package defpackage;

import android.net.Uri;
import java.io.IOException;
public final class r88 implements vh6 {
    public final long a;
    public final da3 b;
    public final byte c;
    public final udb d;
    public final q88 e;
    public volatile Object f;

    public r88(yja yjaVar) {
        this.d = new udb((x93) yjaVar.c);
        this.b = (da3) yjaVar.d;
        this.c = (byte) 4;
        this.e = (q88) yjaVar.e;
        this.a = qh6.h.getAndIncrement();
    }

    @Override
    public final void a() {
        this.d.b = 0L;
        ba3 ba3Var = new ba3(this.d, this.b);
        try {
            ba3Var.a.open(ba3Var.b);
            ba3Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.s(uri, ba3Var);
            try {
                ba3Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = spc.a;
            try {
                ba3Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override
    public final void c() {
    }

    public r88(x93 x93Var, da3 da3Var, int i, q88 q88Var) {
        this.d = new udb(x93Var);
        this.b = da3Var;
        this.c = i;
        this.e = q88Var;
        this.a = qh6.h.getAndIncrement();
    }
}
