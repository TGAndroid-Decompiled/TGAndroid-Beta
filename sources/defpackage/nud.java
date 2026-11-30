package defpackage;

import java.util.Iterator;
public final class nud extends aqd {
    public final transient Object s;

    public nud(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final lpd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            rnd rndVar = lpd.n;
            if (objArr[i] == null) {
                m6d.h(ck9.k(i, "at index "));
                return null;
            }
        }
        return lpd.A(1, objArr);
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
        return new urd(this.s);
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
        return me4.y("[", this.s.toString(), "]");
    }

    @Override
    public final mcc u() {
        return new urd(this.s);
    }
}
