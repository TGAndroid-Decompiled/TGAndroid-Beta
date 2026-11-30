package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class k9d implements fg0 {
    public final a15 a;
    public final go b;
    public vj5 c;
    public Set d;
    public boolean e;
    public final k15 f;

    public k9d(k15 k15Var, a15 a15Var, go goVar) {
        Objects.requireNonNull(k15Var);
        this.f = k15Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = a15Var;
        this.b = goVar;
    }

    @Override
    public final void a(ft2 ft2Var) {
        this.f.y.post(new ftd((Object) this, (Object) ft2Var, false, (byte) 12));
    }

    public final void b(ft2 ft2Var) {
        i9d i9dVar = (i9d) this.f.s.get(this.b);
        if (i9dVar != null) {
            i9dVar.k(ft2Var);
        }
    }
}
