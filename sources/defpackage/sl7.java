package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
public final class sl7 extends r3 {
    public final r3 e;
    public final bj4 f;

    public sl7(r3 r3Var, bj4 bj4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = bj4Var;
    }

    @Override
    public final void b() {
        this.e.b();
    }

    @Override
    public final Map d() {
        return new bn6(this.e.a(), new fp6(this, (byte) 13));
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
        return new rw5(this.e.g().iterator(), new ym6(this.f));
    }

    @Override
    public final Collection i(Object obj) {
        return gxe.b((List) this.e.i(obj), new wm6(this.f, obj));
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
