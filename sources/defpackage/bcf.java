package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class bcf {
    public static boolean a(sga sgaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof xod) {
            collection = ((xod) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > sgaVar.size()) {
            Iterator<E> it = sgaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= sgaVar.remove(obj);
        }
        return z;
    }
}
