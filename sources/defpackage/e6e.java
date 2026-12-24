package defpackage;

import java.util.Iterator;
public final class e6e extends s1e {
    public final transient Object s;

    public e6e(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final d1e A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            izd izdVar = d1e.n;
            if (objArr[i] == null) {
                hed.e(nu9.k(i, "at index "));
                return null;
            }
        }
        return d1e.A(1, objArr);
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
        return new m3e(this.s);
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
        return ho4.x("[", this.s.toString(), "]");
    }

    @Override
    public final xmc u() {
        return new m3e(this.s);
    }
}
