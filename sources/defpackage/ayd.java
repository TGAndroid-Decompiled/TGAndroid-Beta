package defpackage;

import java.util.Iterator;
public final class ayd extends qvd {
    public final transient kyd c;
    public final transient eyd d;

    public ayd(kyd kydVar, eyd eydVar) {
        this.c = kydVar;
        this.d = eydVar;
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
    public final yud k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
