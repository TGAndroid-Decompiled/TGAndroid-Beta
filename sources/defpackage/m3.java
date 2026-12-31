package defpackage;

import java.util.List;
import java.util.ListIterator;
public final class m3 extends e3 implements ListIterator {
    public final n3 e;

    public m3(n3 n3Var, int i) {
        super(n3Var, ((List) n3Var.c).listIterator(i));
        this.e = n3Var;
    }

    @Override
    public final void add(Object obj) {
        n3 n3Var = this.e;
        boolean isEmpty = n3Var.isEmpty();
        c().add(obj);
        ((a3) n3Var.h).f++;
        if (isEmpty) {
            n3Var.c();
        }
    }

    public final ListIterator c() {
        a();
        return (ListIterator) this.b;
    }

    @Override
    public final boolean hasPrevious() {
        return c().hasPrevious();
    }

    @Override
    public final int nextIndex() {
        return c().nextIndex();
    }

    @Override
    public final Object previous() {
        return c().previous();
    }

    @Override
    public final int previousIndex() {
        return c().previousIndex();
    }

    @Override
    public final void set(Object obj) {
        c().set(obj);
    }

    public m3(n3 n3Var) {
        super(n3Var);
        this.e = n3Var;
    }
}
