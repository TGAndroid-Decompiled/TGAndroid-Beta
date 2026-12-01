package defpackage;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class cga extends AbstractSet {
    public final byte a;

    @Override
    public boolean removeAll(Collection collection) {
        switch (this.a) {
            case 0:
                collection.getClass();
                if (collection instanceof zr5) {
                    ie9 ie9Var = (ie9) ((zr5) collection);
                    yr5 yr5Var = ie9Var.h;
                    if (yr5Var == null) {
                        yr5Var = new yr5(ie9Var, (byte) 1);
                        ie9Var.h = yr5Var;
                    }
                    collection = yr5Var;
                }
                boolean z = false;
                if ((collection instanceof Set) && collection.size() > size()) {
                    Iterator<E> it = iterator();
                    while (it.hasNext()) {
                        if (collection.contains(it.next())) {
                            it.remove();
                            z = true;
                        }
                    }
                } else {
                    for (Object obj : collection) {
                        z |= remove(obj);
                    }
                }
                return z;
            case 1:
                return bbf.a(this, collection);
            default:
                return gbf.a(this, collection);
        }
    }

    @Override
    public boolean retainAll(Collection collection) {
        switch (this.a) {
            case 0:
                collection.getClass();
                return super.retainAll(collection);
            case 1:
                collection.getClass();
                return super.retainAll(collection);
            default:
                collection.getClass();
                return super.retainAll(collection);
        }
    }
}
