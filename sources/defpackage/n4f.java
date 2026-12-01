package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class n4f {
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

    public static aga b(Set set, fo8 fo8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof aga) {
                aga agaVar = (aga) sortedSet;
                fo8 fo8Var2 = agaVar.b;
                fo8Var2.getClass();
                return new aga((SortedSet) agaVar.a, new go8(Arrays.asList(fo8Var2, fo8Var)));
            }
            return new aga(sortedSet, fo8Var);
        } else if (set instanceof aga) {
            aga agaVar2 = (aga) set;
            fo8 fo8Var3 = agaVar2.b;
            fo8Var3.getClass();
            return new aga(agaVar2.a, new go8(Arrays.asList(fo8Var3, fo8Var)));
        } else {
            set.getClass();
            return new aga(set, fo8Var);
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

    public static zfa d(bs5 bs5Var, bs5 bs5Var2) {
        x1f.l(bs5Var, "set1");
        x1f.l(bs5Var2, "set2");
        return new zfa(bs5Var, bs5Var2);
    }
}
