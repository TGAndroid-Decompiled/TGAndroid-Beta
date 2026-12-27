package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
public final class bw2 extends qa8 implements Serializable {
    public final Comparator[] a;

    public bw2(a81 a81Var, a81 a81Var2) {
        this.a = new Comparator[]{a81Var, a81Var2};
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int i = 0;
        while (true) {
            Comparator[] comparatorArr = this.a;
            if (i >= comparatorArr.length) {
                return 0;
            }
            int compare = comparatorArr[i].compare(obj, obj2);
            if (compare != 0) {
                return compare;
            }
            i++;
        }
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bw2) {
            return Arrays.equals(this.a, ((bw2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return w50.k(new StringBuilder("Ordering.compound("), Arrays.toString(this.a), ")");
    }
}
