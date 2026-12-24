package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class k35 extends AbstractList implements RandomAccess {
    public final u25[] a;
    public final up4 b;

    public k35(u25[] u25VarArr, up4 up4Var) {
        this.a = u25VarArr;
        this.b = up4Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final Object get(int i) {
        return this.b.B(this.a[i]);
    }

    @Override
    public final int indexOf(Object obj) {
        u25 u25Var;
        if (obj instanceof a27) {
            u25Var = this.b.D((a27) obj);
        } else {
            u25Var = null;
        }
        if (u25Var != null) {
            d53 d53Var = u25.k;
            u25[] u25VarArr = this.a;
            int binarySearch = Arrays.binarySearch(u25VarArr, u25Var, d53Var);
            if (binarySearch >= 0 && u25VarArr[binarySearch] == u25Var) {
                return binarySearch;
            }
            for (int i = 0; i < u25VarArr.length; i++) {
                if (u25VarArr[i].a == u25Var.a) {
                    return i;
                }
            }
            return -1;
        }
        return -1;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        return indexOf(obj);
    }

    @Override
    public final int size() {
        return this.a.length;
    }
}
