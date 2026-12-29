package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class fz4 extends AbstractList implements RandomAccess {
    public final py4[] a;
    public final nk4 b;

    public fz4(py4[] py4VarArr, nk4 nk4Var) {
        this.a = py4VarArr;
        this.b = nk4Var;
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
        return this.b.I1(this.a[i]);
    }

    @Override
    public final int indexOf(Object obj) {
        py4 py4Var;
        if (obj instanceof bw6) {
            py4Var = this.b.a2((bw6) obj);
        } else {
            py4Var = null;
        }
        if (py4Var != null) {
            b23 b23Var = py4.k;
            py4[] py4VarArr = this.a;
            int binarySearch = Arrays.binarySearch(py4VarArr, py4Var, b23Var);
            if (binarySearch >= 0 && py4VarArr[binarySearch] == py4Var) {
                return binarySearch;
            }
            for (int i = 0; i < py4VarArr.length; i++) {
                if (py4VarArr[i].a == py4Var.a) {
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
