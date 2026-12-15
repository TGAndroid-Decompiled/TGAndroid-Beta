package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class daf {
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

    public static mka b(Set set, ms8 ms8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof mka) {
                mka mkaVar = (mka) sortedSet;
                ms8 ms8Var2 = mkaVar.b;
                ms8Var2.getClass();
                return new mka((SortedSet) mkaVar.a, new ns8(Arrays.asList(ms8Var2, ms8Var)));
            }
            return new mka(sortedSet, ms8Var);
        } else if (set instanceof mka) {
            mka mkaVar2 = (mka) set;
            ms8 ms8Var3 = mkaVar2.b;
            ms8Var3.getClass();
            return new mka(mkaVar2.a, new ns8(Arrays.asList(ms8Var3, ms8Var)));
        } else {
            set.getClass();
            return new mka(set, ms8Var);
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

    public static lka d(nv5 nv5Var, nv5 nv5Var2) {
        o7f.l(nv5Var, "set1");
        o7f.l(nv5Var2, "set2");
        return new lka(nv5Var, nv5Var2);
    }
}
