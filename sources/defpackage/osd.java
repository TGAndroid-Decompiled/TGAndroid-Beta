package defpackage;

import java.util.Iterator;
public final class osd extends dqd {
    public final transient xsd c;
    public final transient rsd d;

    public osd(xsd xsdVar, rsd rsdVar) {
        this.c = xsdVar;
        this.d = rsdVar;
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
    public final lpd k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
