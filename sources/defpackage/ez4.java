package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class ez4 extends AbstractList implements RandomAccess {
    public final oy4[] a;
    public final mk4 b;

    public ez4(oy4[] oy4VarArr, mk4 mk4Var) {
        this.a = oy4VarArr;
        this.b = mk4Var;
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
        return this.b.H1(this.a[i]);
    }

    @Override
    public final int indexOf(Object obj) {
        oy4 oy4Var;
        if (obj instanceof uu6) {
            oy4Var = this.b.a2((uu6) obj);
        } else {
            oy4Var = null;
        }
        if (oy4Var != null) {
            a23 a23Var = oy4.k;
            oy4[] oy4VarArr = this.a;
            int binarySearch = Arrays.binarySearch(oy4VarArr, oy4Var, a23Var);
            if (binarySearch >= 0 && oy4VarArr[binarySearch] == oy4Var) {
                return binarySearch;
            }
            for (int i = 0; i < oy4VarArr.length; i++) {
                if (oy4VarArr[i].a == oy4Var.a) {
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
