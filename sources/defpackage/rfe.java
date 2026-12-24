package defpackage;

import java.util.Iterator;
public final class rfe extends dbe {
    public final transient Object s;

    public rfe(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final oae A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            u8e u8eVar = oae.n;
            if (objArr[i] == null) {
                uod.j(dg9.m(i, "at index "));
                return null;
            }
        }
        return oae.A(1, objArr);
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
        return new xce(this.s);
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
        return yz6.m("[", this.s.toString(), "]");
    }

    @Override
    public final fvc u() {
        return new xce(this.s);
    }
}
