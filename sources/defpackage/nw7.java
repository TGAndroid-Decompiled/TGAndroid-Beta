package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
public final class nw7 extends r3 {
    public final r3 e;
    public final sp4 f;

    public nw7(r3 r3Var, sp4 sp4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = sp4Var;
    }

    @Override
    public final void b() {
        this.e.b();
    }

    @Override
    public final Map d() {
        return new dy6(this.e.a(), new gs6(this, (byte) 18));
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
        return new m76(this.e.g().iterator(), new ay6(this.f));
    }

    @Override
    public final Collection i(Object obj) {
        return uff.b((List) this.e.i(obj), new yx6(this.f, obj));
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
