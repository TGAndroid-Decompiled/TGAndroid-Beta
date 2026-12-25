package defpackage;

import java.util.Collection;
import java.util.Comparator;
import java.util.SortedSet;
public abstract class etf {
    public static bqf a;

    public static synchronized ksf a(orf orfVar) {
        ksf ksfVar;
        synchronized (etf.class) {
            bqf bqfVar = a;
            if (bqfVar == null) {
                bqfVar = new bqf((byte) 1);
                a = bqfVar;
            }
            ksfVar = (ksf) bqfVar.c(orfVar);
        }
        return ksfVar;
    }

    public static boolean b(Comparator comparator, Collection collection) {
        Object obj;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            obj = ((SortedSet) collection).comparator();
            if (obj == null) {
                obj = lce.b;
            }
        } else if (collection instanceof ebe) {
            obj = ((ebe) collection).s;
        } else {
            return false;
        }
        return comparator.equals(obj);
    }
}
