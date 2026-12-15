package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class ogf {
    public static boolean a(lka lkaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof ftd) {
            collection = ((ftd) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > lkaVar.size()) {
            Iterator<E> it = lkaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= lkaVar.remove(obj);
        }
        return z;
    }
}
