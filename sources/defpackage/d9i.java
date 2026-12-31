package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class d9i {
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

    public static tea b(Set set, xo8 xo8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof tea) {
                tea teaVar = (tea) sortedSet;
                xo8 xo8Var2 = teaVar.b;
                xo8Var2.getClass();
                return new tea((SortedSet) teaVar.a, new yo8(Arrays.asList(xo8Var2, xo8Var)));
            }
            return new tea(sortedSet, xo8Var);
        } else if (set instanceof tea) {
            tea teaVar2 = (tea) set;
            xo8 xo8Var3 = teaVar2.b;
            xo8Var3.getClass();
            return new tea(teaVar2.a, new yo8(Arrays.asList(xo8Var3, xo8Var)));
        } else {
            set.getClass();
            return new tea(set, xo8Var);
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

    public static sea d(hs5 hs5Var, hs5 hs5Var2) {
        a7i.l(hs5Var, "set1");
        a7i.l(hs5Var2, "set2");
        return new sea(hs5Var, hs5Var2, (byte) 0);
    }
}
