package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class jxh {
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

    public static jja b(Set set, cs8 cs8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof jja) {
                jja jjaVar = (jja) sortedSet;
                cs8 cs8Var2 = jjaVar.b;
                cs8Var2.getClass();
                return new jja((SortedSet) jjaVar.a, new ds8(Arrays.asList(cs8Var2, cs8Var)));
            }
            return new jja(sortedSet, cs8Var);
        } else if (set instanceof jja) {
            jja jjaVar2 = (jja) set;
            cs8 cs8Var3 = jjaVar2.b;
            cs8Var3.getClass();
            return new jja(jjaVar2.a, new ds8(Arrays.asList(cs8Var3, cs8Var)));
        } else {
            set.getClass();
            return new jja(set, cs8Var);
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

    public static ija d(pv5 pv5Var, pv5 pv5Var2) {
        evh.l(pv5Var, "set1");
        evh.l(pv5Var2, "set2");
        return new ija(pv5Var, pv5Var2, (byte) 0);
    }
}
