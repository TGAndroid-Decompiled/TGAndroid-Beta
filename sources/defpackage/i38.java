package defpackage;

import android.net.Uri;
import java.io.IOException;
public final class i38 implements pe6 {
    public final long a;
    public final n93 b;
    public final byte c;
    public final u7b d;
    public final h38 e;
    public volatile Object f;

    public i38(d5d d5dVar) {
        this.d = new u7b((h93) d5dVar.b);
        this.b = (n93) d5dVar.c;
        this.c = (byte) 4;
        this.e = (h38) d5dVar.d;
        this.a = ke6.h.getAndIncrement();
    }

    @Override
    public final void a() {
        this.d.b = 0L;
        l93 l93Var = new l93(this.d, this.b);
        try {
            l93Var.a.open(l93Var.b);
            l93Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.y(uri, l93Var);
            try {
                l93Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = hic.a;
            try {
                l93Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override
    public final void e() {
    }

    public i38(h93 h93Var, n93 n93Var, int i, h38 h38Var) {
        this.d = new u7b(h93Var);
        this.b = n93Var;
        this.c = i;
        this.e = h38Var;
        this.a = ke6.h.getAndIncrement();
    }
}
