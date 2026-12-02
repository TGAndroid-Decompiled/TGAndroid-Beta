package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class fdd implements dh0 {
    public final n35 a;
    public final to b;
    public rm5 c;
    public Set d;
    public boolean e;
    public final x35 f;

    public fdd(x35 x35Var, n35 n35Var, to toVar) {
        Objects.requireNonNull(x35Var);
        this.f = x35Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = n35Var;
        this.b = toVar;
    }

    @Override
    public final void a(ru2 ru2Var) {
        this.f.y.post(new dxd((Object) this, (Object) ru2Var, false, (byte) 12));
    }

    public final void b(ru2 ru2Var) {
        ddd dddVar = (ddd) this.f.s.get(this.b);
        if (dddVar != null) {
            dddVar.k(ru2Var);
        }
    }
}
