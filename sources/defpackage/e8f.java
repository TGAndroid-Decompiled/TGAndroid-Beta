package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class e8f {
    public static boolean a(Set set, Object obj) {
        if (set != obj) {
            if (obj instanceof Set) {
                Set set2 = (Set) obj;
                try {
                    if (set.size() == set2.size()) {
                        if (set.containsAll(set2)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public static dja b(Set set, qr8 qr8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof dja) {
                dja djaVar = (dja) sortedSet;
                qr8 qr8Var2 = djaVar.b;
                qr8Var2.getClass();
                return new dja((SortedSet) djaVar.a, new rr8(Arrays.asList(qr8Var2, qr8Var)));
            }
            return new dja(sortedSet, qr8Var);
        } else if (set instanceof dja) {
            dja djaVar2 = (dja) set;
            qr8 qr8Var3 = djaVar2.b;
            qr8Var3.getClass();
            return new dja(djaVar2.a, new rr8(Arrays.asList(qr8Var3, qr8Var)));
        } else {
            set.getClass();
            return new dja(set, qr8Var);
        }
    }

    public static int c(Set set) {
        int i;
        int i2 = 0;
        for (Object obj : set) {
            if (obj != null) {
                i = obj.hashCode();
            } else {
                i = 0;
            }
            i2 = ~(~(i2 + i));
        }
        return i2;
    }

    public static cja d(ou5 ou5Var, ou5 ou5Var2) {
        p5f.l(ou5Var, "set1");
        p5f.l(ou5Var2, "set2");
        return new cja(ou5Var, ou5Var2);
    }
}
