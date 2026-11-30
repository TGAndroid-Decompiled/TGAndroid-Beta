package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class daf {
    public static boolean a(yea yeaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof eod) {
            collection = ((eod) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > yeaVar.size()) {
            Iterator<E> it = yeaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= yeaVar.remove(obj);
        }
        return z;
    }
}
