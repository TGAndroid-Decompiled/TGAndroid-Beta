package defpackage;

import android.net.Uri;
import java.io.IOException;
public final class h38 implements ne6 {
    public final long a;
    public final m93 b;
    public final byte c;
    public final t7b d;
    public final g38 e;
    public volatile Object f;

    public h38(c5d c5dVar) {
        this.d = new t7b((g93) c5dVar.b);
        this.b = (m93) c5dVar.c;
        this.c = (byte) 4;
        this.e = (g38) c5dVar.d;
        this.a = ie6.h.getAndIncrement();
    }

    @Override
    public final void a() {
        this.d.b = 0L;
        k93 k93Var = new k93(this.d, this.b);
        try {
            k93Var.a.open(k93Var.b);
            k93Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.y(uri, k93Var);
            try {
                k93Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = gic.a;
            try {
                k93Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override
    public final void e() {
    }

    public h38(g93 g93Var, m93 m93Var, int i, g38 g38Var) {
        this.d = new t7b(g93Var);
        this.b = m93Var;
        this.c = i;
        this.e = g38Var;
        this.a = ie6.h.getAndIncrement();
    }
}
