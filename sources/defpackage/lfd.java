package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class lfd implements ph0 {
    public final h55 a;
    public final gp b;
    public io5 c;
    public Set d;
    public boolean e;
    public final q55 f;

    public lfd(q55 q55Var, h55 h55Var, gp gpVar) {
        Objects.requireNonNull(q55Var);
        this.f = q55Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = h55Var;
        this.b = gpVar;
    }

    @Override
    public final void a(av2 av2Var) {
        this.f.y.post(new jzd((Object) this, (Object) av2Var, false, (byte) 12));
    }

    public final void b(av2 av2Var) {
        jfd jfdVar = (jfd) this.f.s.get(this.b);
        if (jfdVar != null) {
            jfdVar.k(av2Var);
        }
    }
}
