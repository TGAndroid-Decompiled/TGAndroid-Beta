package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class rsf {
    public static boolean a(cta ctaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof v4e) {
            collection = ((v4e) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > ctaVar.size()) {
            Iterator<E> it = ctaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= ctaVar.remove(obj);
        }
        return z;
    }
}
