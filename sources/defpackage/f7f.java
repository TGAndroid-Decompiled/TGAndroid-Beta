package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class f7f {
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

    public static xha b(Set set, eq8 eq8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof xha) {
                xha xhaVar = (xha) sortedSet;
                eq8 eq8Var2 = xhaVar.b;
                eq8Var2.getClass();
                return new xha((SortedSet) xhaVar.a, new fq8(Arrays.asList(eq8Var2, eq8Var)));
            }
            return new xha(sortedSet, eq8Var);
        } else if (set instanceof xha) {
            xha xhaVar2 = (xha) set;
            eq8 eq8Var3 = xhaVar2.b;
            eq8Var3.getClass();
            return new xha(xhaVar2.a, new fq8(Arrays.asList(eq8Var3, eq8Var)));
        } else {
            set.getClass();
            return new xha(set, eq8Var);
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

    public static wha d(dt5 dt5Var, dt5 dt5Var2) {
        q4f.l(dt5Var, "set1");
        q4f.l(dt5Var2, "set2");
        return new wha(dt5Var, dt5Var2);
    }
}
