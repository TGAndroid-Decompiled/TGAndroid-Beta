package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class sgf {
    public static boolean a(oka okaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof jtd) {
            collection = ((jtd) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > okaVar.size()) {
            Iterator<E> it = okaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= okaVar.remove(obj);
        }
        return z;
    }
}
