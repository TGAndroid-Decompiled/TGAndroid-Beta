package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class ohd implements ph0 {
    public final z55 a;
    public final hp b;
    public gp5 c;
    public Set d;
    public boolean e;
    public final j65 f;

    public ohd(j65 j65Var, z55 z55Var, hp hpVar) {
        Objects.requireNonNull(j65Var);
        this.f = j65Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = z55Var;
        this.b = hpVar;
    }

    @Override
    public final void a(mv2 mv2Var) {
        this.f.y.post(new n1e((Object) this, (Object) mv2Var, false, (byte) 12));
    }

    public final void b(mv2 mv2Var) {
        mhd mhdVar = (mhd) this.f.s.get(this.b);
        if (mhdVar != null) {
            mhdVar.k(mv2Var);
        }
    }
}
