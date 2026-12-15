package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class cy4 extends AbstractList implements RandomAccess {
    public final kx4[] a;
    public final pd3 b;

    public cy4(kx4[] kx4VarArr, pd3 pd3Var) {
        this.a = kx4VarArr;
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
        kx4 kx4Var;
        if (obj instanceof tu6) {
            kx4Var = this.b.G((tu6) obj);
        } else {
            kx4Var = null;
        }
        if (kx4Var != null) {
            v23 v23Var = kx4.k;
            kx4[] kx4VarArr = this.a;
            int binarySearch = Arrays.binarySearch(kx4VarArr, kx4Var, v23Var);
            if (binarySearch >= 0 && kx4VarArr[binarySearch] == kx4Var) {
                return binarySearch;
            }
            for (int i = 0; i < kx4VarArr.length; i++) {
                if (kx4VarArr[i].a == kx4Var.a) {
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
