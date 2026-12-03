package defpackage;

import java.util.Iterator;
public final class iyd extends vtd {
    public final transient Object s;

    public iyd(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final gtd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            mrd mrdVar = gtd.n;
            if (objArr[i] == null) {
                g7d.j(cn9.k(i, "at index "));
                return null;
            }
        }
        return gtd.A(1, objArr);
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
        return new pvd(this.s);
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
        return ig4.y("[", this.s.toString(), "]");
    }

    @Override
    public final ufc u() {
        return new pvd(this.s);
    }
}
