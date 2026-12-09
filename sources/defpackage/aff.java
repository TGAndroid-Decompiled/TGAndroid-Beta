package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class aff {
    public static boolean a(fja fjaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof vsd) {
            collection = ((vsd) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > fjaVar.size()) {
            Iterator<E> it = fjaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= fjaVar.remove(obj);
        }
        return z;
    }
}
