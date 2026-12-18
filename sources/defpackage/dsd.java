package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class dsd implements bi0 {
    public final oa5 a;
    public final ip b;
    public au5 c;
    public Set d;
    public boolean e;
    public final za5 f;

    public dsd(za5 za5Var, oa5 oa5Var, ip ipVar) {
        Objects.requireNonNull(za5Var);
        this.f = za5Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = oa5Var;
        this.b = ipVar;
    }

    @Override
    public final void a(sw2 sw2Var) {
        this.f.y.post(new a15((Object) this, (Object) sw2Var, false, (byte) 15));
    }

    public final void b(sw2 sw2Var) {
        bsd bsdVar = (bsd) this.f.s.get(this.b);
        if (bsdVar != null) {
            bsdVar.k(sw2Var);
        }
    }
}
