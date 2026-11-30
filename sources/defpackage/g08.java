package defpackage;

import android.net.Uri;
import java.io.IOException;
public final class g08 implements sb6 {
    public final long a;
    public final w73 b;
    public final byte c;
    public final p4b d;
    public final f08 e;
    public volatile Object f;

    public g08(i1d i1dVar) {
        this.d = new p4b((q73) i1dVar.b);
        this.b = (w73) i1dVar.c;
        this.c = (byte) 4;
        this.e = (f08) i1dVar.d;
        this.a = nb6.h.getAndIncrement();
    }

    @Override
    public final void a() {
        this.d.b = 0L;
        u73 u73Var = new u73(this.d, this.b);
        try {
            u73Var.a.open(u73Var.b);
            u73Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.I(uri, u73Var);
            try {
                u73Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = xec.a;
            try {
                u73Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override
    public final void c() {
    }

    public g08(q73 q73Var, w73 w73Var, int i, f08 f08Var) {
        this.d = new p4b(q73Var);
        this.b = w73Var;
        this.c = i;
        this.e = f08Var;
        this.a = nb6.h.getAndIncrement();
    }
}
