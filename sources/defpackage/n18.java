package defpackage;

import android.net.Uri;
import java.io.IOException;
public final class n18 implements wc6 {
    public final long a;
    public final z73 b;
    public final byte c;
    public final v5b d;
    public final m18 e;
    public volatile Object f;

    public n18(a3d a3dVar) {
        this.d = new v5b((t73) a3dVar.b);
        this.b = (z73) a3dVar.c;
        this.c = (byte) 4;
        this.e = (m18) a3dVar.d;
        this.a = rc6.h.getAndIncrement();
    }

    @Override
    public final void a() {
        this.d.b = 0L;
        x73 x73Var = new x73(this.d, this.b);
        try {
            x73Var.a.open(x73Var.b);
            x73Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.w(uri, x73Var);
            try {
                x73Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = egc.a;
            try {
                x73Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override
    public final void c() {
    }

    public n18(t73 t73Var, z73 z73Var, int i, m18 m18Var) {
        this.d = new v5b(t73Var);
        this.b = z73Var;
        this.c = i;
        this.e = m18Var;
        this.a = rc6.h.getAndIncrement();
    }
}
