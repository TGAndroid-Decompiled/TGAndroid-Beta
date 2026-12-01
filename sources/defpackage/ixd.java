package defpackage;

import java.util.Iterator;
public final class ixd extends wsd {
    public final transient Object s;

    public ixd(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final gsd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            mqd mqdVar = gsd.n;
            if (objArr[i] == null) {
                s5d.j(mm9.j(i, "at index "));
                return null;
            }
        }
        return gsd.A(1, objArr);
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
        return new qud(this.s);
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
        return sw6.o("[", this.s.toString(), "]");
    }

    @Override
    public final yec u() {
        return new qud(this.s);
    }
}
