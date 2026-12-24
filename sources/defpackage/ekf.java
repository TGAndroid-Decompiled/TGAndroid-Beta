package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class ekf {
    public static boolean a(lma lmaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof dyd) {
            collection = ((dyd) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > lmaVar.size()) {
            Iterator<E> it = lmaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= lmaVar.remove(obj);
        }
        return z;
    }
}
