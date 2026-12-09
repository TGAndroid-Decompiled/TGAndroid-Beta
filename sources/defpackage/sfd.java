package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class sfd implements oh0 {
    public final h55 a;
    public final gp b;
    public jo5 c;
    public Set d;
    public boolean e;
    public final q55 f;

    public sfd(q55 q55Var, h55 h55Var, gp gpVar) {
        Objects.requireNonNull(q55Var);
        this.f = q55Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = h55Var;
        this.b = gpVar;
    }

    @Override
    public final void a(bv2 bv2Var) {
        this.f.y.post(new qzd((Object) this, (Object) bv2Var, false, (byte) 12));
    }

    public final void b(bv2 bv2Var) {
        qfd qfdVar = (qfd) this.f.s.get(this.b);
        if (qfdVar != null) {
            qfdVar.k(bv2Var);
        }
    }
}
