package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class mx4 extends AbstractList implements RandomAccess {
    public final vw4[] a;
    public final w64 b;

    public mx4(vw4[] vw4VarArr, w64 w64Var) {
        this.a = vw4VarArr;
        this.b = w64Var;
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
        return this.b.M(this.a[i]);
    }

    @Override
    public final int indexOf(Object obj) {
        vw4 vw4Var;
        if (obj instanceof vt6) {
            vw4Var = this.b.R((vt6) obj);
        } else {
            vw4Var = null;
        }
        if (vw4Var != null) {
            j23 j23Var = vw4.k;
            vw4[] vw4VarArr = this.a;
            int binarySearch = Arrays.binarySearch(vw4VarArr, vw4Var, j23Var);
            if (binarySearch >= 0 && vw4VarArr[binarySearch] == vw4Var) {
                return binarySearch;
            }
            for (int i = 0; i < vw4VarArr.length; i++) {
                if (vw4VarArr[i].a == vw4Var.a) {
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
