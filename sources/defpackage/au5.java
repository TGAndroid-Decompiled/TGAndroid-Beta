package defpackage;

import java.util.Iterator;
import java.util.ListIterator;
public final class au5 extends bu5 {
    public final transient int c;
    public final transient int d;
    public final bu5 e;

    public au5(bu5 bu5Var, int i, int i2) {
        this.e = bu5Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final Object get(int i) {
        g5f.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override
    public final Object[] j() {
        return this.e.j();
    }

    @Override
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final int size() {
        return this.d;
    }

    @Override
    public final bu5 subList(int i, int i2) {
        g5f.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override
    public final ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
