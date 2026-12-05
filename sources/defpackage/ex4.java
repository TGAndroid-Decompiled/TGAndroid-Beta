package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class ex4 extends AbstractList implements RandomAccess {
    public final nw4[] a;
    public final ap3 b;

    public ex4(nw4[] nw4VarArr, ap3 ap3Var) {
        this.a = nw4VarArr;
        this.b = ap3Var;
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
        return this.b.C(this.a[i]);
    }

    @Override
    public final int indexOf(Object obj) {
        nw4 nw4Var;
        if (obj instanceof ws6) {
            nw4Var = this.b.I((ws6) obj);
        } else {
            nw4Var = null;
        }
        if (nw4Var != null) {
            b23 b23Var = nw4.k;
            nw4[] nw4VarArr = this.a;
            int binarySearch = Arrays.binarySearch(nw4VarArr, nw4Var, b23Var);
            if (binarySearch >= 0 && nw4VarArr[binarySearch] == nw4Var) {
                return binarySearch;
            }
            for (int i = 0; i < nw4VarArr.length; i++) {
                if (nw4VarArr[i].a == nw4Var.a) {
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
