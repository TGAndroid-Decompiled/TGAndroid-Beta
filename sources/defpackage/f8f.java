package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class f8f {
    public static boolean a(sda sdaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof bld) {
            collection = ((bld) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > sdaVar.size()) {
            Iterator<E> it = sdaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= sdaVar.remove(obj);
        }
        return z;
    }
}
