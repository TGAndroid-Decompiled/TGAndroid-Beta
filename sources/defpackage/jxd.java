package defpackage;

import java.util.Iterator;
public final class jxd extends xsd {
    public final transient Object s;

    public jxd(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final hsd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            nqd nqdVar = hsd.n;
            if (objArr[i] == null) {
                u5d.j(nm9.j(i, "at index "));
                return null;
            }
        }
        return hsd.A(1, objArr);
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
        return new rud(this.s);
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
    public final afc u() {
        return new rud(this.s);
    }
}
