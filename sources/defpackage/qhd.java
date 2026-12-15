package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class qhd implements ph0 {
    public final b65 a;
    public final hp b;
    public ip5 c;
    public Set d;
    public boolean e;
    public final l65 f;

    public qhd(l65 l65Var, b65 b65Var, hp hpVar) {
        Objects.requireNonNull(l65Var);
        this.f = l65Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = b65Var;
        this.b = hpVar;
    }

    @Override
    public final void a(mv2 mv2Var) {
        this.f.y.post(new p1e((Object) this, (Object) mv2Var, false, (byte) 12));
    }

    public final void b(mv2 mv2Var) {
        ohd ohdVar = (ohd) this.f.s.get(this.b);
        if (ohdVar != null) {
            ohdVar.k(mv2Var);
        }
    }
}
