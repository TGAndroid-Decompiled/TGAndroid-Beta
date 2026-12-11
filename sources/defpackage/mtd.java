package defpackage;

import java.util.Iterator;
public final class mtd extends sqd {
    public final transient wtd h;
    public final transient qtd n;

    public mtd(wtd wtdVar, qtd qtdVar) {
        super((byte) 1);
        this.h = wtdVar;
        this.n = qtdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.h.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int h(Object[] objArr) {
        return this.n.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        return this.n.listIterator(0);
    }

    @Override
    public final int size() {
        this.h.getClass();
        return 1;
    }
}
