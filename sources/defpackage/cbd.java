package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class cbd implements fg0 {
    public final v15 a;
    public final ho b;
    public zk5 c;
    public Set d;
    public boolean e;
    public final e25 f;

    public cbd(e25 e25Var, v15 v15Var, ho hoVar) {
        Objects.requireNonNull(e25Var);
        this.f = e25Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = v15Var;
        this.b = hoVar;
    }

    @Override
    public final void a(gt2 gt2Var) {
        this.f.y.post(new avd((Object) this, (Object) gt2Var, false, (byte) 12));
    }

    public final void b(gt2 gt2Var) {
        abd abdVar = (abd) this.f.s.get(this.b);
        if (abdVar != null) {
            abdVar.k(gt2Var);
        }
    }
}
