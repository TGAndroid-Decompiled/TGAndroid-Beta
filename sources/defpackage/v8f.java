package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class v8f {
    public static boolean a(yda ydaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof ymd) {
            collection = ((ymd) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > ydaVar.size()) {
            Iterator<E> it = ydaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= ydaVar.remove(obj);
        }
        return z;
    }
}
