package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class amf {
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

    public static ata b(Set set, rz8 rz8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof ata) {
                ata ataVar = (ata) sortedSet;
                rz8 rz8Var2 = ataVar.b;
                rz8Var2.getClass();
                return new ata((SortedSet) ataVar.a, new sz8(Arrays.asList(rz8Var2, rz8Var)));
            }
            return new ata(sortedSet, rz8Var);
        } else if (set instanceof ata) {
            ata ataVar2 = (ata) set;
            rz8 rz8Var3 = ataVar2.b;
            rz8Var3.getClass();
            return new ata(ataVar2.a, new sz8(Arrays.asList(rz8Var3, rz8Var)));
        } else {
            set.getClass();
            return new ata(set, rz8Var);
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

    public static zsa d(j16 j16Var, j16 j16Var2) {
        tjf.l(j16Var, "set1");
        tjf.l(j16Var2, "set2");
        return new zsa(j16Var, j16Var2, (byte) 0);
    }
}
