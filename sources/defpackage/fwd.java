package defpackage;

import java.util.Iterator;
public final class fwd extends srd {
    public final transient Object s;

    public fwd(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final drd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            jpd jpdVar = drd.n;
            if (objArr[i] == null) {
                p4d.j(jl9.j(i, "at index "));
                return null;
            }
        }
        return drd.A(1, objArr);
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
        return new mtd(this.s);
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
        return uv6.o("[", this.s.toString(), "]");
    }

    @Override
    public final tdc u() {
        return new mtd(this.s);
    }
}
