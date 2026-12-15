package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class dy4 extends AbstractList implements RandomAccess {
    public final lx4[] a;
    public final pd3 b;

    public dy4(lx4[] lx4VarArr, pd3 pd3Var) {
        this.a = lx4VarArr;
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
        lx4 lx4Var;
        if (obj instanceof uu6) {
            lx4Var = this.b.G((uu6) obj);
        } else {
            lx4Var = null;
        }
        if (lx4Var != null) {
            v23 v23Var = lx4.k;
            lx4[] lx4VarArr = this.a;
            int binarySearch = Arrays.binarySearch(lx4VarArr, lx4Var, v23Var);
            if (binarySearch >= 0 && lx4VarArr[binarySearch] == lx4Var) {
                return binarySearch;
            }
            for (int i = 0; i < lx4VarArr.length; i++) {
                if (lx4VarArr[i].a == lx4Var.a) {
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
