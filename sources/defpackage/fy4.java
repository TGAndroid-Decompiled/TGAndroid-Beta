package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class fy4 extends AbstractList implements RandomAccess {
    public final nx4[] a;
    public final pd3 b;

    public fy4(nx4[] nx4VarArr, pd3 pd3Var) {
        this.a = nx4VarArr;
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
        nx4 nx4Var;
        if (obj instanceof wu6) {
            nx4Var = this.b.G((wu6) obj);
        } else {
            nx4Var = null;
        }
        if (nx4Var != null) {
            v23 v23Var = nx4.k;
            nx4[] nx4VarArr = this.a;
            int binarySearch = Arrays.binarySearch(nx4VarArr, nx4Var, v23Var);
            if (binarySearch >= 0 && nx4VarArr[binarySearch] == nx4Var) {
                return binarySearch;
            }
            for (int i = 0; i < nx4VarArr.length; i++) {
                if (nx4VarArr[i].a == nx4Var.a) {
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
