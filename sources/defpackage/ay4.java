package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class ay4 extends AbstractList implements RandomAccess {
    public final ix4[] a;
    public final pd3 b;

    public ay4(ix4[] ix4VarArr, pd3 pd3Var) {
        this.a = ix4VarArr;
        this.b = pd3Var;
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
        ix4 ix4Var;
        if (obj instanceof qu6) {
            ix4Var = this.b.G((qu6) obj);
        } else {
            ix4Var = null;
        }
        if (ix4Var != null) {
            v23 v23Var = ix4.k;
            ix4[] ix4VarArr = this.a;
            int binarySearch = Arrays.binarySearch(ix4VarArr, ix4Var, v23Var);
            if (binarySearch >= 0 && ix4VarArr[binarySearch] == ix4Var) {
                return binarySearch;
            }
            for (int i = 0; i < ix4VarArr.length; i++) {
                if (ix4VarArr[i].a == ix4Var.a) {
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
