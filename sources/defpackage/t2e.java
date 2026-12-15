package defpackage;

import java.util.Iterator;
public final class t2e extends gyd {
    public final transient Object s;

    public t2e(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final qxd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            wvd wvdVar = qxd.n;
            if (objArr[i] == null) {
                zad.f(qs9.j(i, "at index "));
                return null;
            }
        }
        return qxd.A(1, objArr);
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
        return new a0e(this.s);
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
        return jo4.x("[", this.s.toString(), "]");
    }

    @Override
    public final dkc u() {
        return new a0e(this.s);
    }
}
