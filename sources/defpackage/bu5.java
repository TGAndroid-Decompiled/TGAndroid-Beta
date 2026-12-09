package defpackage;

import java.util.Iterator;
import java.util.ListIterator;
public final class bu5 extends cu5 {
    public final transient int c;
    public final transient int d;
    public final cu5 e;

    public bu5(cu5 cu5Var, int i, int i2) {
        this.e = cu5Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final Object get(int i) {
        p5f.j(i, this.d);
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
    public final cu5 subList(int i, int i2) {
        p5f.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override
    public final ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
