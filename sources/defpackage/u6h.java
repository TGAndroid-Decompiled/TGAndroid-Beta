package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class u6h {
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

    public static tta b(Set set, n09 n09Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof tta) {
                tta ttaVar = (tta) sortedSet;
                n09 n09Var2 = ttaVar.b;
                n09Var2.getClass();
                return new tta((SortedSet) ttaVar.a, new o09(Arrays.asList(n09Var2, n09Var)));
            }
            return new tta(sortedSet, n09Var);
        } else if (set instanceof tta) {
            tta ttaVar2 = (tta) set;
            n09 n09Var3 = ttaVar2.b;
            n09Var3.getClass();
            return new tta(ttaVar2.a, new o09(Arrays.asList(n09Var3, n09Var)));
        } else {
            set.getClass();
            return new tta(set, n09Var);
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

    public static sta d(f16 f16Var, f16 f16Var2) {
        i4h.l(f16Var, "set1");
        i4h.l(f16Var2, "set2");
        return new sta(f16Var, f16Var2, (byte) 0);
    }
}
