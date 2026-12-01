package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class hbf {
    public static boolean a(dga dgaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof jpd) {
            collection = ((jpd) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > dgaVar.size()) {
            Iterator<E> it = dgaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= dgaVar.remove(obj);
        }
        return z;
    }
}
