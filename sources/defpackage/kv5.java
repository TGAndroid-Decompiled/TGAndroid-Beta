package defpackage;

import java.util.Iterator;
import java.util.ListIterator;
public final class kv5 extends lv5 {
    public final transient int c;
    public final transient int d;
    public final lv5 e;

    public kv5(lv5 lv5Var, int i, int i2) {
        this.e = lv5Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final Object get(int i) {
        vaf.j(i, this.d);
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
    public final lv5 subList(int i, int i2) {
        vaf.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override
    public final ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
