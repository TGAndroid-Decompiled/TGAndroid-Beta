package defpackage;

import android.net.Uri;
import java.io.IOException;
public final class r28 implements ud6 {
    public final long a;
    public final t83 b;
    public final byte c;
    public final a7b d;
    public final q28 e;
    public volatile Object f;

    public r28(d4d d4dVar) {
        this.d = new a7b((n83) d4dVar.b);
        this.b = (t83) d4dVar.c;
        this.c = (byte) 4;
        this.e = (q28) d4dVar.d;
        this.a = pd6.h.getAndIncrement();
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
            String str = jhc.a;
            try {
                r83Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override
    public final void e() {
    }

    public r28(n83 n83Var, t83 t83Var, int i, q28 q28Var) {
        this.d = new a7b(n83Var);
        this.b = t83Var;
        this.c = i;
        this.e = q28Var;
        this.a = pd6.h.getAndIncrement();
    }
}
