package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class dbf {
    public static boolean a(zfa zfaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof fpd) {
            collection = ((fpd) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > zfaVar.size()) {
            Iterator<E> it = zfaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= zfaVar.remove(obj);
        }
        return z;
    }
}
