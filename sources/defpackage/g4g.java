package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class g4g implements fi0 {
    public final p75 a;
    public final tp b;
    public jp5 c;
    public Set d;
    public boolean e;
    public final z75 f;

    public g4g(z75 z75Var, p75 p75Var, tp tpVar) {
        Objects.requireNonNull(z75Var);
        this.f = z75Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = p75Var;
        this.b = tpVar;
    }

    @Override
    public final void a(vu2 vu2Var) {
        this.f.y.post(new zx4((Object) this, (Object) vu2Var, false, (byte) 15));
    }

    public final void b(vu2 vu2Var) {
        e4g e4gVar = (e4g) this.f.s.get(this.b);
        if (e4gVar != null) {
            e4gVar.k(vu2Var);
        }
    }
}
