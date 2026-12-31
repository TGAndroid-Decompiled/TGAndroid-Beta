package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class qhi {
    public static boolean a(vea veaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof nsg) {
            collection = ((nsg) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > veaVar.size()) {
            Iterator<E> it = veaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= veaVar.remove(obj);
        }
        return z;
    }
}
