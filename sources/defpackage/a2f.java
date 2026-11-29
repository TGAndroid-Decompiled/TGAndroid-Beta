package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class a2f {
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

    public static wda b(Set set, bm8 bm8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof wda) {
                wda wdaVar = (wda) sortedSet;
                bm8 bm8Var2 = wdaVar.b;
                bm8Var2.getClass();
                return new wda((SortedSet) wdaVar.a, new cm8(Arrays.asList(bm8Var2, bm8Var)));
            }
            return new wda(sortedSet, bm8Var);
        } else if (set instanceof wda) {
            wda wdaVar2 = (wda) set;
            bm8 bm8Var3 = wdaVar2.b;
            bm8Var3.getClass();
            return new wda(wdaVar2.a, new cm8(Arrays.asList(bm8Var3, bm8Var)));
        } else {
            set.getClass();
            return new wda(set, bm8Var);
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

    public static vda d(wq5 wq5Var, wq5 wq5Var2) {
        kze.l(wq5Var, "set1");
        kze.l(wq5Var2, "set2");
        return new vda(wq5Var, wq5Var2);
    }
}
