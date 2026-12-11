package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class lef {
    public static boolean a(yia yiaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof drd) {
            collection = ((drd) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > yiaVar.size()) {
            Iterator<E> it = yiaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= yiaVar.remove(obj);
        }
        return z;
    }
}
