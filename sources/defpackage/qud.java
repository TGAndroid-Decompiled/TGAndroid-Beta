package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class qud implements bj0 {
    public final yb5 a;
    public final iq b;
    public hv5 c;
    public Set d;
    public boolean e;
    public final hc5 f;

    public qud(hc5 hc5Var, yb5 yb5Var, iq iqVar) {
        Objects.requireNonNull(hc5Var);
        this.f = hc5Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = yb5Var;
        this.b = iqVar;
    }

    @Override
    public final void a(vx2 vx2Var) {
        this.f.y.post(new f25((Object) this, (Object) vx2Var, false, (byte) 15));
    }

    public final void b(vx2 vx2Var) {
        oud oudVar = (oud) this.f.s.get(this.b);
        if (oudVar != null) {
            oudVar.k(vx2Var);
        }
    }
}
