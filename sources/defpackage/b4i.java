package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class b4i {
    public static z0i a;

    public static synchronized h3i a(l2i l2iVar) {
        h3i h3iVar;
        synchronized (b4i.class) {
            z0i z0iVar = a;
            if (z0iVar == null) {
                z0iVar = new z0i((byte) 1);
                a = z0iVar;
            }
            h3iVar = (h3i) z0iVar.c(l2iVar);
        }
        return h3iVar;
    }

    public static boolean b(lja ljaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof rfg) {
            collection = ((rfg) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > ljaVar.size()) {
            Iterator<E> it = ljaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= ljaVar.remove(obj);
        }
        return z;
    }
}
