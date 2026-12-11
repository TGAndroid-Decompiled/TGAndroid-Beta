package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class v7f {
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

    public static wia b(Set set, gr8 gr8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof wia) {
                wia wiaVar = (wia) sortedSet;
                gr8 gr8Var2 = wiaVar.b;
                gr8Var2.getClass();
                return new wia((SortedSet) wiaVar.a, new hr8(Arrays.asList(gr8Var2, gr8Var)));
            }
            return new wia(sortedSet, gr8Var);
        } else if (set instanceof wia) {
            wia wiaVar2 = (wia) set;
            gr8 gr8Var3 = wiaVar2.b;
            gr8Var3.getClass();
            return new wia(wiaVar2.a, new hr8(Arrays.asList(gr8Var3, gr8Var)));
        } else {
            set.getClass();
            return new wia(set, gr8Var);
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

    public static via d(nu5 nu5Var, nu5 nu5Var2) {
        g5f.l(nu5Var, "set1");
        g5f.l(nu5Var2, "set2");
        return new via(nu5Var, nu5Var2);
    }
}
