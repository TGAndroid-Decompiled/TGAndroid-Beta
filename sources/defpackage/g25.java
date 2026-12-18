package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class g25 extends AbstractList implements RandomAccess {
    public final q15[] a;
    public final br4 b;

    public g25(q15[] q15VarArr, br4 br4Var) {
        this.a = q15VarArr;
        this.b = br4Var;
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
        return this.b.A(this.a[i]);
    }

    @Override
    public final int indexOf(Object obj) {
        q15 q15Var;
        if (obj instanceof p07) {
            q15Var = this.b.C((p07) obj);
        } else {
            q15Var = null;
        }
        if (q15Var != null) {
            a43 a43Var = q15.k;
            q15[] q15VarArr = this.a;
            int binarySearch = Arrays.binarySearch(q15VarArr, q15Var, a43Var);
            if (binarySearch >= 0 && q15VarArr[binarySearch] == q15Var) {
                return binarySearch;
            }
            for (int i = 0; i < q15VarArr.length; i++) {
                if (q15VarArr[i].a == q15Var.a) {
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
