package defpackage;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class ika extends AbstractSet {
    public final byte a;

    @Override
    public boolean removeAll(Collection collection) {
        switch (this.a) {
            case 0:
                collection.getClass();
                if (collection instanceof gv5) {
                    li9 li9Var = (li9) ((gv5) collection);
                    fv5 fv5Var = li9Var.h;
                    if (fv5Var == null) {
                        fv5Var = new fv5(li9Var, (byte) 1);
                        li9Var.h = fv5Var;
                    }
                    collection = fv5Var;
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
                return egf.a(this, collection);
            default:
                return mgf.a(this, collection);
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
