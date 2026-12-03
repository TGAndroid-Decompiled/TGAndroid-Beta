package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class l5f {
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

    public static qga b(Set set, vo8 vo8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof qga) {
                qga qgaVar = (qga) sortedSet;
                vo8 vo8Var2 = qgaVar.b;
                vo8Var2.getClass();
                return new qga((SortedSet) qgaVar.a, new wo8(Arrays.asList(vo8Var2, vo8Var)));
            }
            return new qga(sortedSet, vo8Var);
        } else if (set instanceof qga) {
            qga qgaVar2 = (qga) set;
            vo8 vo8Var3 = qgaVar2.b;
            vo8Var3.getClass();
            return new qga(qgaVar2.a, new wo8(Arrays.asList(vo8Var3, vo8Var)));
        } else {
            set.getClass();
            return new qga(set, vo8Var);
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

    public static pga d(ws5 ws5Var, ws5 ws5Var2) {
        v2f.l(ws5Var, "set1");
        v2f.l(ws5Var2, "set2");
        return new pga(ws5Var, ws5Var2);
    }
}
