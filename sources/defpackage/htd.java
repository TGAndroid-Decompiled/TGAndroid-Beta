package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class htd implements bj0 {
    public final vb5 a;
    public final iq b;
    public dv5 c;
    public Set d;
    public boolean e;
    public final ec5 f;

    public htd(ec5 ec5Var, vb5 vb5Var, iq iqVar) {
        Objects.requireNonNull(ec5Var);
        this.f = ec5Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = vb5Var;
        this.b = iqVar;
    }

    @Override
    public final void a(tx2 tx2Var) {
        this.f.y.post(new d25((Object) this, (Object) tx2Var, false, (byte) 15));
    }

    public final void b(tx2 tx2Var) {
        ftd ftdVar = (ftd) this.f.s.get(this.b);
        if (ftdVar != null) {
            ftdVar.k(tx2Var);
        }
    }
}
