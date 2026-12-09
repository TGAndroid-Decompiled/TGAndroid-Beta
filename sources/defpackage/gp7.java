package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
public final class gp7 extends r3 {
    public final r3 e;
    public final wr3 f;

    public gp7(r3 r3Var, wr3 wr3Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = wr3Var;
    }

    @Override
    public final void b() {
        this.e.b();
    }

    @Override
    public final Map d() {
        return new qq6(this.e.a(), new dp6(this, (byte) 15));
    }

    @Override
    public final Collection e() {
        return new q3(this, (byte) 0);
    }

    @Override
    public final Set f() {
        return this.e.j();
    }

    @Override
    public final Iterator h() {
        return new e06(this.e.g().iterator(), new nq6(this.f));
    }

    @Override
    public final Collection i(Object obj) {
        return z1f.b((List) this.e.i(obj), new lq6(this.f, obj));
    }

    @Override
    public final boolean k(Object obj, Object obj2) {
        return i(obj).remove(obj2);
    }

    @Override
    public final int l() {
        return this.e.l();
    }
}
