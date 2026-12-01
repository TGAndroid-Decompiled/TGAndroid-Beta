package defpackage;

import android.net.Uri;
import java.io.IOException;
public final class o28 implements td6 {
    public final long a;
    public final t83 b;
    public final byte c;
    public final x6b d;
    public final n28 e;
    public volatile Object f;

    public o28(a4d a4dVar) {
        this.d = new x6b((n83) a4dVar.b);
        this.b = (t83) a4dVar.c;
        this.c = (byte) 4;
        this.e = (n28) a4dVar.d;
        this.a = od6.h.getAndIncrement();
    }

    @Override
    public final void a() {
        this.d.b = 0L;
        r83 r83Var = new r83(this.d, this.b);
        try {
            r83Var.a.open(r83Var.b);
            r83Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.y(uri, r83Var);
            try {
                r83Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = ghc.a;
            try {
                r83Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override
    public final void e() {
    }

    public o28(n83 n83Var, t83 t83Var, int i, n28 n28Var) {
        this.d = new x6b(n83Var);
        this.b = t83Var;
        this.c = i;
        this.e = n28Var;
        this.a = od6.h.getAndIncrement();
    }
}
