package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class baf {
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

    public static kka b(Set set, ks8 ks8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof kka) {
                kka kkaVar = (kka) sortedSet;
                ks8 ks8Var2 = kkaVar.b;
                ks8Var2.getClass();
                return new kka((SortedSet) kkaVar.a, new ls8(Arrays.asList(ks8Var2, ks8Var)));
            }
            return new kka(sortedSet, ks8Var);
        } else if (set instanceof kka) {
            kka kkaVar2 = (kka) set;
            ks8 ks8Var3 = kkaVar2.b;
            ks8Var3.getClass();
            return new kka(kkaVar2.a, new ls8(Arrays.asList(ks8Var3, ks8Var)));
        } else {
            set.getClass();
            return new kka(set, ks8Var);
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

    public static jka d(lv5 lv5Var, lv5 lv5Var2) {
        m7f.l(lv5Var, "set1");
        m7f.l(lv5Var2, "set2");
        return new jka(lv5Var, lv5Var2);
    }
}
