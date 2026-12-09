package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class ox4 extends AbstractList implements RandomAccess {
    public final xw4[] a;
    public final tm4 b;

    public ox4(xw4[] xw4VarArr, tm4 tm4Var) {
        this.a = xw4VarArr;
        this.b = tm4Var;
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
        return this.b.S(this.a[i]);
    }

    @Override
    public final int indexOf(Object obj) {
        xw4 xw4Var;
        if (obj instanceof hu6) {
            xw4Var = this.b.W((hu6) obj);
        } else {
            xw4Var = null;
        }
        if (xw4Var != null) {
            l23 l23Var = xw4.k;
            xw4[] xw4VarArr = this.a;
            int binarySearch = Arrays.binarySearch(xw4VarArr, xw4Var, l23Var);
            if (binarySearch >= 0 && xw4VarArr[binarySearch] == xw4Var) {
                return binarySearch;
            }
            for (int i = 0; i < xw4VarArr.length; i++) {
                if (xw4VarArr[i].a == xw4Var.a) {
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
