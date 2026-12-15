package defpackage;

import android.net.Uri;
import java.io.IOException;
public final class u68 implements eh6 {
    public final long a;
    public final ia3 b;
    public final byte c;
    public final ubb d;
    public final t68 e;
    public volatile Object f;

    public u68(wha whaVar) {
        this.d = new ubb((ca3) whaVar.c);
        this.b = (ia3) whaVar.d;
        this.c = (byte) 4;
        this.e = (t68) whaVar.e;
        this.a = zg6.h.getAndIncrement();
    }

    @Override
    public final void a() {
        this.d.b = 0L;
        ga3 ga3Var = new ga3(this.d, this.b);
        try {
            ga3Var.a.open(ga3Var.b);
            ga3Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.s(uri, ga3Var);
            try {
                ga3Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = gmc.a;
            try {
                ga3Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override
    public final void c() {
    }

    public u68(ca3 ca3Var, ia3 ia3Var, int i, t68 t68Var) {
        this.d = new ubb(ca3Var);
        this.b = ia3Var;
        this.c = i;
        this.e = t68Var;
        this.a = zg6.h.getAndIncrement();
    }
}
