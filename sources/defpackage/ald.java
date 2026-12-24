package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class ald implements ph0 {
    public final k65 a;
    public final hp b;
    public tp5 c;
    public Set d;
    public boolean e;
    public final t65 f;

    public ald(t65 t65Var, k65 k65Var, hp hpVar) {
        Objects.requireNonNull(t65Var);
        this.f = t65Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = k65Var;
        this.b = hpVar;
    }

    @Override
    public final void a(kv2 kv2Var) {
        this.f.y.post(new y4e((Object) this, (Object) kv2Var, false, (byte) 12));
    }

    public final void b(kv2 kv2Var) {
        ykd ykdVar = (ykd) this.f.s.get(this.b);
        if (ykdVar != null) {
            ykdVar.k(kv2Var);
        }
    }
}
