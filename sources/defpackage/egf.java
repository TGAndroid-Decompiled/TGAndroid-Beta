package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class egf {
    public static boolean a(ika ikaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof vsd) {
            collection = ((vsd) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > ikaVar.size()) {
            Iterator<E> it = ikaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= ikaVar.remove(obj);
        }
        return z;
    }
}
