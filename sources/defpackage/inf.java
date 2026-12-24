package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class inf {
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

    public static aua b(Set set, q09 q09Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof aua) {
                aua auaVar = (aua) sortedSet;
                q09 q09Var2 = auaVar.b;
                q09Var2.getClass();
                return new aua((SortedSet) auaVar.a, new r09(Arrays.asList(q09Var2, q09Var)));
            }
            return new aua(sortedSet, q09Var);
        } else if (set instanceof aua) {
            aua auaVar2 = (aua) set;
            q09 q09Var3 = auaVar2.b;
            q09Var3.getClass();
            return new aua(auaVar2.a, new r09(Arrays.asList(q09Var3, q09Var)));
        } else {
            set.getClass();
            return new aua(set, q09Var);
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

    public static zta d(n16 n16Var, n16 n16Var2) {
        alf.l(n16Var, "set1");
        alf.l(n16Var2, "set2");
        return new zta(n16Var, n16Var2, (byte) 0);
    }
}
