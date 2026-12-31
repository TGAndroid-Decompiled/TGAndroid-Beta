package defpackage;

import java.util.List;
import java.util.ListIterator;
public final class ckg extends e3 implements ListIterator {
    public final n3 e;

    public ckg(n3 n3Var, int i) {
        super(n3Var, ((List) n3Var.c).listIterator(i), (byte) 0);
        this.e = n3Var;
    }

    @Override
    public final void add(Object obj) {
        n3 n3Var = this.e;
        boolean isEmpty = n3Var.isEmpty();
        b();
        ((ListIterator) this.b).add(obj);
        ((blg) n3Var.h).d++;
        if (isEmpty) {
            n3Var.k();
        }
    }

    @Override
    public final boolean hasPrevious() {
        b();
        return ((ListIterator) this.b).hasPrevious();
    }

    @Override
    public final int nextIndex() {
        b();
        return ((ListIterator) this.b).nextIndex();
    }

    @Override
    public final Object previous() {
        b();
        return ((ListIterator) this.b).previous();
    }

    @Override
    public final int previousIndex() {
        b();
        return ((ListIterator) this.b).previousIndex();
    }

    @Override
    public final void set(Object obj) {
        b();
        ((ListIterator) this.b).set(obj);
    }

    public ckg(n3 n3Var) {
        super(n3Var, (byte) 0);
        this.e = n3Var;
    }
}
