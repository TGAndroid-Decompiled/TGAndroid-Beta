package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class dhd implements ph0 {
    public final w55 a;
    public final hp b;
    public dp5 c;
    public Set d;
    public boolean e;
    public final g65 f;

    public dhd(g65 g65Var, w55 w55Var, hp hpVar) {
        Objects.requireNonNull(g65Var);
        this.f = g65Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = w55Var;
        this.b = hpVar;
    }

    @Override
    public final void a(mv2 mv2Var) {
        this.f.y.post(new b1e((Object) this, (Object) mv2Var, false, (byte) 12));
    }

    public final void b(mv2 mv2Var) {
        bhd bhdVar = (bhd) this.f.s.get(this.b);
        if (bhdVar != null) {
            bhdVar.k(mv2Var);
        }
    }
}
