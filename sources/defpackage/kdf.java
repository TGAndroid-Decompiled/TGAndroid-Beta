package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class kdf {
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

    public static jma b(Set set, cu8 cu8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof jma) {
                jma jmaVar = (jma) sortedSet;
                cu8 cu8Var2 = jmaVar.b;
                cu8Var2.getClass();
                return new jma((SortedSet) jmaVar.a, new du8(Arrays.asList(cu8Var2, cu8Var)));
            }
            return new jma(sortedSet, cu8Var);
        } else if (set instanceof jma) {
            jma jmaVar2 = (jma) set;
            cu8 cu8Var3 = jmaVar2.b;
            cu8Var3.getClass();
            return new jma(jmaVar2.a, new du8(Arrays.asList(cu8Var3, cu8Var)));
        } else {
            set.getClass();
            return new jma(set, cu8Var);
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

    public static ima d(xv5 xv5Var, xv5 xv5Var2) {
        vaf.l(xv5Var, "set1");
        vaf.l(xv5Var2, "set2");
        return new ima(xv5Var, xv5Var2);
    }
}
