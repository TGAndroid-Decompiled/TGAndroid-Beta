package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class b1i {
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

    public static ela b(Set set, ut8 ut8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof ela) {
                ela elaVar = (ela) sortedSet;
                ut8 ut8Var2 = elaVar.b;
                ut8Var2.getClass();
                return new ela((SortedSet) elaVar.a, new vt8(Arrays.asList(ut8Var2, ut8Var)));
            }
            return new ela(sortedSet, ut8Var);
        } else if (set instanceof ela) {
            ela elaVar2 = (ela) set;
            ut8 ut8Var3 = elaVar2.b;
            ut8Var3.getClass();
            return new ela(elaVar2.a, new vt8(Arrays.asList(ut8Var3, ut8Var)));
        } else {
            set.getClass();
            return new ela(set, ut8Var);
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

    public static dla d(rv5 rv5Var, rv5 rv5Var2) {
        wyh.l(rv5Var, "set1");
        wyh.l(rv5Var2, "set2");
        return new dla(rv5Var, rv5Var2, (byte) 0);
    }
}
