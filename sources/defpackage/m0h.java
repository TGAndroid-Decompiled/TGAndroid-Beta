package defpackage;

import java.util.Iterator;
public final class m0h extends bwg {
    public final transient Object s;

    public m0h(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final mvg A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            stg stgVar = mvg.n;
            if (objArr[i] == null) {
                scg.i(loa.k(i, "at index "));
                return null;
            }
        }
        return mvg.A(1, objArr);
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
        return new uxg(this.s);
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
        return zo6.o("[", this.s.toString(), "]");
    }

    @Override
    public final vgf u() {
        return new uxg(this.s);
    }
}
