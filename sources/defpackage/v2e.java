package defpackage;

import java.util.Iterator;
public final class v2e extends iyd {
    public final transient Object s;

    public v2e(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final sxd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            yvd yvdVar = sxd.n;
            if (objArr[i] == null) {
                bbd.f(ss9.j(i, "at index "));
                return null;
            }
        }
        return sxd.A(1, objArr);
    }

    @Override
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override
    public final Iterator iterator() {
        return new c0e(this.s);
    }

    @Override
    public final int p(Object[] objArr) {
        objArr[0] = this.s;
        return 1;
    }

    @Override
    public final int size() {
        return 1;
    }

    @Override
    public final String toString() {
        return jo4.x("[", this.s.toString(), "]");
    }

    @Override
    public final fkc u() {
        return new c0e(this.s);
    }
}
