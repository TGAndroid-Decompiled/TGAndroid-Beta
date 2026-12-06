package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class jx4 extends AbstractList implements RandomAccess {
    public final sw4[] a;
    public final mx4 b;

    public jx4(sw4[] sw4VarArr, mx4 mx4Var) {
        this.a = sw4VarArr;
        this.b = mx4Var;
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
        return this.b.a(this.a[i]);
    }

    @Override
    public final int indexOf(Object obj) {
        sw4 sw4Var;
        if (obj instanceof ct6) {
            sw4Var = this.b.b((ct6) obj);
        } else {
            sw4Var = null;
        }
        if (sw4Var != null) {
            g23 g23Var = sw4.k;
            sw4[] sw4VarArr = this.a;
            int binarySearch = Arrays.binarySearch(sw4VarArr, sw4Var, g23Var);
            if (binarySearch >= 0 && sw4VarArr[binarySearch] == sw4Var) {
                return binarySearch;
            }
            for (int i = 0; i < sw4VarArr.length; i++) {
                if (sw4VarArr[i].a == sw4Var.a) {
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
