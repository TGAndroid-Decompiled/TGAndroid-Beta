package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class mrf {
    public static boolean a(lsa lsaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof p3e) {
            collection = ((p3e) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > lsaVar.size()) {
            Iterator<E> it = lsaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= lsaVar.remove(obj);
        }
        return z;
    }
}
