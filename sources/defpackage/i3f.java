package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class i3f {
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

    public static wea b(Set set, an8 an8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof wea) {
                wea weaVar = (wea) sortedSet;
                an8 an8Var2 = weaVar.b;
                an8Var2.getClass();
                return new wea((SortedSet) weaVar.a, new bn8(Arrays.asList(an8Var2, an8Var)));
            }
            return new wea(sortedSet, an8Var);
        } else if (set instanceof wea) {
            wea weaVar2 = (wea) set;
            an8 an8Var3 = weaVar2.b;
            an8Var3.getClass();
            return new wea(weaVar2.a, new bn8(Arrays.asList(an8Var3, an8Var)));
        } else {
            set.getClass();
            return new wea(set, an8Var);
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

    public static vea d(er5 er5Var, er5 er5Var2) {
        u0f.l(er5Var, "set1");
        u0f.l(er5Var2, "set2");
        return new vea(er5Var, er5Var2);
    }
}
