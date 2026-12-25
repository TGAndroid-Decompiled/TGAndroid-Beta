package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class i35 extends AbstractList implements RandomAccess {
    public final s25[] a;
    public final sp4 b;

    public i35(s25[] s25VarArr, sp4 sp4Var) {
        this.a = s25VarArr;
        this.b = sp4Var;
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
        s25 s25Var;
        if (obj instanceof l17) {
            s25Var = this.b.D((l17) obj);
        } else {
            s25Var = null;
        }
        if (s25Var != null) {
            b53 b53Var = s25.k;
            s25[] s25VarArr = this.a;
            int binarySearch = Arrays.binarySearch(s25VarArr, s25Var, b53Var);
            if (binarySearch >= 0 && s25VarArr[binarySearch] == s25Var) {
                return binarySearch;
            }
            for (int i = 0; i < s25VarArr.length; i++) {
                if (s25VarArr[i].a == s25Var.a) {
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
