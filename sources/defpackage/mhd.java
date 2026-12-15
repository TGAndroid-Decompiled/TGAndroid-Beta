package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class mhd implements ph0 {
    public final y55 a;
    public final hp b;
    public fp5 c;
    public Set d;
    public boolean e;
    public final i65 f;

    public mhd(i65 i65Var, y55 y55Var, hp hpVar) {
        Objects.requireNonNull(i65Var);
        this.f = i65Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = y55Var;
        this.b = hpVar;
    }

    @Override
    public final void a(mv2 mv2Var) {
        this.f.y.post(new l1e((Object) this, (Object) mv2Var, false, (byte) 12));
    }

    public final void b(mv2 mv2Var) {
        khd khdVar = (khd) this.f.s.get(this.b);
        if (khdVar != null) {
            khdVar.k(mv2Var);
        }
    }
}
