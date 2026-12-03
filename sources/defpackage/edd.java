package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class edd implements dh0 {
    public final m35 a;
    public final to b;
    public qm5 c;
    public Set d;
    public boolean e;
    public final w35 f;

    public edd(w35 w35Var, m35 m35Var, to toVar) {
        Objects.requireNonNull(w35Var);
        this.f = w35Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = m35Var;
        this.b = toVar;
    }

    @Override
    public final void a(ru2 ru2Var) {
        this.f.y.post(new cxd((Object) this, (Object) ru2Var, false, (byte) 12));
    }

    public final void b(ru2 ru2Var) {
        cdd cddVar = (cdd) this.f.s.get(this.b);
        if (cddVar != null) {
            cddVar.k(ru2Var);
        }
    }
}
