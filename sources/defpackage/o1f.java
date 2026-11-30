package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class o1f {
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

    public static qda b(Set set, rl8 rl8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof qda) {
                qda qdaVar = (qda) sortedSet;
                rl8 rl8Var2 = qdaVar.b;
                rl8Var2.getClass();
                return new qda((SortedSet) qdaVar.a, new sl8(Arrays.asList(rl8Var2, rl8Var)));
            }
            return new qda(sortedSet, rl8Var);
        } else if (set instanceof qda) {
            qda qdaVar2 = (qda) set;
            rl8 rl8Var3 = qdaVar2.b;
            rl8Var3.getClass();
            return new qda(qdaVar2.a, new sl8(Arrays.asList(rl8Var3, rl8Var)));
        } else {
            set.getClass();
            return new qda(set, rl8Var);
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

    public static pda d(aq5 aq5Var, aq5 aq5Var2) {
        yye.l(aq5Var, "set1");
        yye.l(aq5Var2, "set2");
        return new pda(aq5Var, aq5Var2);
    }
}
