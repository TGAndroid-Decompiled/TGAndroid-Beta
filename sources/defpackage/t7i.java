package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class t7i {
    public static boolean a(gla glaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof ljg) {
            collection = ((ljg) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > glaVar.size()) {
            Iterator<E> it = glaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= glaVar.remove(obj);
        }
        return z;
    }
}
