package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class vkf {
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

    public static jsa b(Set set, dz8 dz8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof jsa) {
                jsa jsaVar = (jsa) sortedSet;
                dz8 dz8Var2 = jsaVar.b;
                dz8Var2.getClass();
                return new jsa((SortedSet) jsaVar.a, new ez8(Arrays.asList(dz8Var2, dz8Var)));
            }
            return new jsa(sortedSet, dz8Var);
        } else if (set instanceof jsa) {
            jsa jsaVar2 = (jsa) set;
            dz8 dz8Var3 = jsaVar2.b;
            dz8Var3.getClass();
            return new jsa(jsaVar2.a, new ez8(Arrays.asList(dz8Var3, dz8Var)));
        } else {
            set.getClass();
            return new jsa(set, dz8Var);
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

    public static isa d(g06 g06Var, g06 g06Var2) {
        nif.l(g06Var, "set1");
        nif.l(g06Var2, "set2");
        return new isa(g06Var, g06Var2, (byte) 0);
    }
}
