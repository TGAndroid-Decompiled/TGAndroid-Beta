package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class c16 extends ej0 implements Serializable {
    public final transient er9 e;
    public final transient int f;

    public c16(er9 er9Var, int i) {
        this.e = er9Var;
        this.f = i;
    }

    @Override
    public final boolean c(Object obj) {
        if (obj != null && super.c(obj)) {
            return true;
        }
        return false;
    }

    @Override
    public final Collection e() {
        return new h16(this);
    }

    @Override
    public final Collection g() {
        return (w06) super.g();
    }

    @Override
    public final Iterator h() {
        return new g16(this);
    }

    @Override
    public final Collection i(Object obj) {
        b16 b16Var = (b16) this.e.get(obj);
        if (b16Var == null) {
            bw4 bw4Var = b16.b;
            return zq9.e;
        }
        return b16Var;
    }

    @Override
    public final Set j() {
        return this.e.keySet();
    }

    @Override
    public final boolean k(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int l() {
        return this.f;
    }

    @Override
    public f16 a() {
        return this.e;
    }
}
