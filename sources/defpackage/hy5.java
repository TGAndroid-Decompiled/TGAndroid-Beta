package defpackage;

import java.util.ArrayDeque;
import java.util.Iterator;
public final class hy5 implements Iterator {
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
                if (it4 instanceof hy5) {
                    hy5 hy5Var = (hy5) it4;
                    this.b = hy5Var.b;
                    ArrayDeque arrayDeque2 = this.d;
                    if (arrayDeque2 == null) {
                        arrayDeque2 = new ArrayDeque();
                        this.d = arrayDeque2;
                    }
                    arrayDeque2.addFirst(this.c);
                    if (hy5Var.d != null) {
                        while (!hy5Var.d.isEmpty()) {
                            this.d.addFirst((Iterator) hy5Var.d.removeLast());
                        }
                    }
                    this.c = hy5Var.c;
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
        c85.o();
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
        une.b("no calls to next() since the last call to remove()");
    }
}
