package defpackage;

import java.util.Iterator;
public final class fxd extends tsd {
    public final transient Object s;

    public fxd(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final dsd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            jqd jqdVar = dsd.n;
            if (objArr[i] == null) {
                p5d.j(jm9.j(i, "at index "));
                return null;
            }
        }
        return dsd.A(1, objArr);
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
        return new nud(this.s);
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
        return rw6.o("[", this.s.toString(), "]");
    }

    @Override
    public final vec u() {
        return new nud(this.s);
    }
}
