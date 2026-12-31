package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
public final class tm7 extends s3 {
    public final s3 e;
    public final q56 f;

    public tm7(s3 s3Var, q56 q56Var) {
        s3Var.getClass();
        this.e = s3Var;
        this.f = q56Var;
    }

    @Override
    public final void b() {
        this.e.b();
    }

    @Override
    public final Map d() {
        return new yo6(this.e.a(), new q56(this, (byte) 23));
    }

    @Override
    public final Collection e() {
        return new r3(this, (byte) 0);
    }

    @Override
    public final Set f() {
        return this.e.j();
    }

    @Override
    public final Iterator h() {
        return new fy5(this.e.g().iterator(), new ot4(this.f, (byte) 1));
    }

    @Override
    public final Collection i(Object obj) {
        return w2i.b((List) this.e.i(obj), new sm7(this, obj));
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
