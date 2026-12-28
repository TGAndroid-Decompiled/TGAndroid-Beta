package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class f4i {
    public static boolean a(lja ljaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof dhg) {
            collection = ((dhg) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > ljaVar.size()) {
            Iterator<E> it = ljaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= ljaVar.remove(obj);
        }
        return z;
    }
}
