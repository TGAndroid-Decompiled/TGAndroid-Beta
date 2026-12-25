package defpackage;

import java.util.Iterator;
public final class iee extends v9e {
    public final transient Object s;

    public iee(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final f9e A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            l7e l7eVar = f9e.n;
            if (objArr[i] == null) {
                pod.j(bxb.i(i, "at index "));
                return null;
            }
        }
        return f9e.A(1, objArr);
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
        return new pbe(this.s);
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
        return jz6.n("[", this.s.toString(), "]");
    }

    @Override
    public final wtc u() {
        return new pbe(this.s);
    }
}
