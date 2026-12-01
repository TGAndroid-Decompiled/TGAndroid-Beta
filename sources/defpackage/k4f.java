package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class k4f {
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

    public static xfa b(Set set, co8 co8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof xfa) {
                xfa xfaVar = (xfa) sortedSet;
                co8 co8Var2 = xfaVar.b;
                co8Var2.getClass();
                return new xfa((SortedSet) xfaVar.a, new do8(Arrays.asList(co8Var2, co8Var)));
            }
            return new xfa(sortedSet, co8Var);
        } else if (set instanceof xfa) {
            xfa xfaVar2 = (xfa) set;
            co8 co8Var3 = xfaVar2.b;
            co8Var3.getClass();
            return new xfa(xfaVar2.a, new do8(Arrays.asList(co8Var3, co8Var)));
        } else {
            set.getClass();
            return new xfa(set, co8Var);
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

    public static wfa d(as5 as5Var, as5 as5Var2) {
        u1f.l(as5Var, "set1");
        u1f.l(as5Var2, "set2");
        return new wfa(as5Var, as5Var2);
    }
}
