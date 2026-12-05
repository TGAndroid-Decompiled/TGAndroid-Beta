package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class ted implements eh0 {
    public final w35 a;
    public final uo b;
    public zm5 c;
    public Set d;
    public boolean e;
    public final g45 f;

    public ted(g45 g45Var, w35 w35Var, uo uoVar) {
        Objects.requireNonNull(g45Var);
        this.f = g45Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = w35Var;
        this.b = uoVar;
    }

    @Override
    public final void a(su2 su2Var) {
        this.f.y.post(new syd((Object) this, (Object) su2Var, false, (byte) 12));
    }

    public final void b(su2 su2Var) {
        red redVar = (red) this.f.s.get(this.b);
        if (redVar != null) {
            redVar.k(su2Var);
        }
    }
}
