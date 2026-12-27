package defpackage;

import java.util.ArrayDeque;
import java.util.Iterator;
public final class j76 implements Iterator {
    public Iterator a;
    public Iterator b;
    public Iterator c;
    public ArrayDeque d;

    @Override
    public final boolean hasNext() {
        Iterator it;
        while (true) {
            Iterator it2 = this.b;
            it2.getClass();
            if (!it2.hasNext()) {
                while (true) {
                    Iterator it3 = this.c;
                    if (it3 != null && it3.hasNext()) {
                        it = this.c;
                        break;
                    }
                    ArrayDeque arrayDeque = this.d;
                    if (arrayDeque == null || arrayDeque.isEmpty()) {
                        break;
                    }
                    this.c = (Iterator) this.d.removeFirst();
                }
                it = null;
                this.c = it;
                if (it == null) {
                    return false;
                }
                Iterator it4 = (Iterator) it.next();
                this.b = it4;
                if (it4 instanceof j76) {
                    j76 j76Var = (j76) it4;
                    this.b = j76Var.b;
                    ArrayDeque arrayDeque2 = this.d;
                    if (arrayDeque2 == null) {
                        arrayDeque2 = new ArrayDeque();
                        this.d = arrayDeque2;
                    }
                    arrayDeque2.addFirst(this.c);
                    if (j76Var.d != null) {
                        while (!j76Var.d.isEmpty()) {
                            this.d.addFirst((Iterator) j76Var.d.removeLast());
                        }
                    }
                    this.c = j76Var.c;
                }
            } else {
                return true;
            }
        }
    }

    @Override
    public final Object next() {
        if (hasNext()) {
            Iterator it = this.b;
            this.a = it;
            return it.next();
        }
        ye5.p();
        return null;
    }

    @Override
    public final void remove() {
        Iterator it = this.a;
        if (it != null) {
            it.remove();
            this.a = null;
            return;
        }
        dld.b("no calls to next() since the last call to remove()");
    }
}
