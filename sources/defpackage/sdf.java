package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class sdf {
    public static boolean a(zha zhaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof nqd) {
            collection = ((nqd) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > zhaVar.size()) {
            Iterator<E> it = zhaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= zhaVar.remove(obj);
        }
        return z;
    }
}
