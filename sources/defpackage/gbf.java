package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class gbf {
    public static boolean a(cga cgaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof ipd) {
            collection = ((ipd) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > cgaVar.size()) {
            Iterator<E> it = cgaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= cgaVar.remove(obj);
        }
        return z;
    }
}
