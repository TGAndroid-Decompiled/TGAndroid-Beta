package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class o4f {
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

    public static bga b(Set set, go8 go8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof bga) {
                bga bgaVar = (bga) sortedSet;
                go8 go8Var2 = bgaVar.b;
                go8Var2.getClass();
                return new bga((SortedSet) bgaVar.a, new ho8(Arrays.asList(go8Var2, go8Var)));
            }
            return new bga(sortedSet, go8Var);
        } else if (set instanceof bga) {
            bga bgaVar2 = (bga) set;
            go8 go8Var3 = bgaVar2.b;
            go8Var3.getClass();
            return new bga(bgaVar2.a, new ho8(Arrays.asList(go8Var3, go8Var)));
        } else {
            set.getClass();
            return new bga(set, go8Var);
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

    public static aga d(as5 as5Var, as5 as5Var2) {
        y1f.l(as5Var, "set1");
        y1f.l(as5Var2, "set2");
        return new aga(as5Var, as5Var2);
    }
}
