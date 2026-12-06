package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class fef {
    public static boolean a(kia kiaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof dsd) {
            collection = ((dsd) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > kiaVar.size()) {
            Iterator<E> it = kiaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= kiaVar.remove(obj);
        }
        return z;
    }
}
