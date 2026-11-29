package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
public final class ll7 extends r3 {
    public final r3 e;
    public final dj4 f;

    public ll7(r3 r3Var, dj4 dj4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = dj4Var;
    }

    @Override
    public final void b() {
        this.e.b();
    }

    @Override
    public final Map d() {
        return new sm6(this.e.a(), new lh6(this, (byte) 17));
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
        return new jw5(this.e.g().iterator(), new pm6(this.f));
    }

    @Override
    public final Collection i(Object obj) {
        return yve.b((List) this.e.i(obj), new nm6(this.f, obj));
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
