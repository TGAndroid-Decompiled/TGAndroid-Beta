package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class pw4 extends AbstractList implements RandomAccess {
    public final zv4[] a;
    public final bn3 b;

    public pw4(zv4[] zv4VarArr, bn3 bn3Var) {
        this.a = zv4VarArr;
        this.b = bn3Var;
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
        return this.b.o(this.a[i]);
    }

    @Override
    public final int indexOf(Object obj) {
        zv4 zv4Var;
        if (obj instanceof ds6) {
            zv4Var = this.b.p((ds6) obj);
        } else {
            zv4Var = null;
        }
        if (zv4Var != null) {
            m03 m03Var = zv4.k;
            zv4[] zv4VarArr = this.a;
            int binarySearch = Arrays.binarySearch(zv4VarArr, zv4Var, m03Var);
            if (binarySearch >= 0 && zv4VarArr[binarySearch] == zv4Var) {
                return binarySearch;
            }
            for (int i = 0; i < zv4VarArr.length; i++) {
                if (zv4VarArr[i].a == zv4Var.a) {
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
