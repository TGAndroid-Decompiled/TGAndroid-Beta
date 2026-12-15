package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class p9f {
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

    public static gka b(Set set, gs8 gs8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof gka) {
                gka gkaVar = (gka) sortedSet;
                gs8 gs8Var2 = gkaVar.b;
                gs8Var2.getClass();
                return new gka((SortedSet) gkaVar.a, new hs8(Arrays.asList(gs8Var2, gs8Var)));
            }
            return new gka(sortedSet, gs8Var);
        } else if (set instanceof gka) {
            gka gkaVar2 = (gka) set;
            gs8 gs8Var3 = gkaVar2.b;
            gs8Var3.getClass();
            return new gka(gkaVar2.a, new hs8(Arrays.asList(gs8Var3, gs8Var)));
        } else {
            set.getClass();
            return new gka(set, gs8Var);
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

    public static fka d(iv5 iv5Var, iv5 iv5Var2) {
        a7f.l(iv5Var, "set1");
        a7f.l(iv5Var2, "set2");
        return new fka(iv5Var, iv5Var2);
    }
}
