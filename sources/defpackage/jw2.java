package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
public final class jw2 extends ua8 implements Serializable {
    public final Comparator[] a;

    public jw2(g81 g81Var, g81 g81Var2) {
        this.a = new Comparator[]{g81Var, g81Var2};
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
        if (obj instanceof jw2) {
            return Arrays.equals(this.a, ((jw2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return y50.k(new StringBuilder("Ordering.compound("), Arrays.toString(this.a), ")");
    }
}
