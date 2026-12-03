package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class tw4 extends AbstractList implements RandomAccess {
    public final dw4[] a;
    public final ww4 b;

    public tw4(dw4[] dw4VarArr, ww4 ww4Var) {
        this.a = dw4VarArr;
        this.b = ww4Var;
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
        dw4 dw4Var;
        if (obj instanceof ks6) {
            dw4Var = this.b.b((ks6) obj);
        } else {
            dw4Var = null;
        }
        if (dw4Var != null) {
            b23 b23Var = dw4.k;
            dw4[] dw4VarArr = this.a;
            int binarySearch = Arrays.binarySearch(dw4VarArr, dw4Var, b23Var);
            if (binarySearch >= 0 && dw4VarArr[binarySearch] == dw4Var) {
                return binarySearch;
            }
            for (int i = 0; i < dw4VarArr.length; i++) {
                if (dw4VarArr[i].a == dw4Var.a) {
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
