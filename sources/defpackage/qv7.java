package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
public final class qv7 extends r3 {
    public final r3 e;
    public final br4 f;

    public qv7(r3 r3Var, br4 br4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = br4Var;
    }

    @Override
    public final void b() {
        this.e.b();
    }

    @Override
    public final Map d() {
        return new ix6(this.e.a(), new vw6(this, (byte) 15));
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
        return new h66(this.e.g().iterator(), new fx6(this.f));
    }

    @Override
    public final Collection i(Object obj) {
        return pef.b((List) this.e.i(obj), new dx6(this.f, obj));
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
