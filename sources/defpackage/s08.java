package defpackage;

import android.net.Uri;
import java.io.IOException;
public final class s08 implements nc6 {
    public final long a;
    public final v83 b;
    public final byte c;
    public final v4b d;
    public final r08 e;
    public volatile Object f;

    public s08(t1d t1dVar) {
        this.d = new v4b((p83) t1dVar.b);
        this.b = (v83) t1dVar.c;
        this.c = (byte) 4;
        this.e = (r08) t1dVar.d;
        this.a = ic6.h.getAndIncrement();
    }

    @Override
    public final void a() {
        this.d.b = 0L;
        t83 t83Var = new t83(this.d, this.b);
        try {
            t83Var.a.open(t83Var.b);
            t83Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.C(uri, t83Var);
            try {
                t83Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = ifc.a;
            try {
                t83Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override
    public final void c() {
    }

    public s08(p83 p83Var, v83 v83Var, int i, r08 r08Var) {
        this.d = new v4b(p83Var);
        this.b = v83Var;
        this.c = i;
        this.e = r08Var;
        this.a = ic6.h.getAndIncrement();
    }
}
