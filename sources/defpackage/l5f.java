package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class l5f {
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

    public static pga b(Set set, uo8 uo8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof pga) {
                pga pgaVar = (pga) sortedSet;
                uo8 uo8Var2 = pgaVar.b;
                uo8Var2.getClass();
                return new pga((SortedSet) pgaVar.a, new vo8(Arrays.asList(uo8Var2, uo8Var)));
            }
            return new pga(sortedSet, uo8Var);
        } else if (set instanceof pga) {
            pga pgaVar2 = (pga) set;
            uo8 uo8Var3 = pgaVar2.b;
            uo8Var3.getClass();
            return new pga(pgaVar2.a, new vo8(Arrays.asList(uo8Var3, uo8Var)));
        } else {
            set.getClass();
            return new pga(set, uo8Var);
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

    public static oga d(us5 us5Var, us5 us5Var2) {
        v2f.l(us5Var, "set1");
        v2f.l(us5Var2, "set2");
        return new oga(us5Var, us5Var2);
    }
}
