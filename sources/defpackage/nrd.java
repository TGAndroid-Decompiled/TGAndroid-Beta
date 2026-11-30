package defpackage;

import java.util.Iterator;
public final class nrd extends dpd {
    public final transient wrd c;
    public final transient qrd d;

    public nrd(wrd wrdVar, qrd qrdVar) {
        this.c = wrdVar;
        this.d = qrdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.c.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int h(Object[] objArr) {
        return this.d.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        return this.d.listIterator(0);
    }

    @Override
    public final kod k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
