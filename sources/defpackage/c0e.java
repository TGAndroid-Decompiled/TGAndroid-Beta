package defpackage;

import java.util.Iterator;
public final class c0e extends qvd {
    public final transient Object s;

    public c0e(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final bvd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            htd htdVar = bvd.n;
            if (objArr[i] == null) {
                i8d.i(to9.k(i, "at index "));
                return null;
            }
        }
        return bvd.A(1, objArr);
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
        return new kxd(this.s);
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
        return xg4.y("[", this.s.toString(), "]");
    }

    @Override
    public final rhc u() {
        return new kxd(this.s);
    }
}
