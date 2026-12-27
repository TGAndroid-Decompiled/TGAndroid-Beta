package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class jdh {
    public static boolean a(vta vtaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof lpf) {
            collection = ((lpf) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > vtaVar.size()) {
            Iterator<E> it = vtaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= vtaVar.remove(obj);
        }
        return z;
    }
}
