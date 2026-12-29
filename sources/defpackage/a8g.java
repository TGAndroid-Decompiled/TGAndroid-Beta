package defpackage;

import j$.util.Objects;
import java.util.Set;
public final class a8g implements fi0 {
    public final q75 a;
    public final tp b;
    public lp5 c;
    public Set d;
    public boolean e;
    public final a85 f;

    public a8g(a85 a85Var, q75 q75Var, tp tpVar) {
        Objects.requireNonNull(a85Var);
        this.f = a85Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = q75Var;
        this.b = tpVar;
    }

    @Override
    public final void a(wu2 wu2Var) {
        this.f.y.post(new ay4((Object) this, (Object) wu2Var, false, (byte) 15));
    }

    public final void b(wu2 wu2Var) {
        y7g y7gVar = (y7g) this.f.s.get(this.b);
        if (y7gVar != null) {
            y7gVar.k(wu2Var);
        }
    }
}
