package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class e35 extends AbstractList implements RandomAccess {
    public final o25[] a;
    public final h35 b;

    public e35(o25[] o25VarArr, h35 h35Var) {
        this.a = o25VarArr;
        this.b = h35Var;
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
        o25 o25Var;
        if (obj instanceof t17) {
            o25Var = this.b.b((t17) obj);
        } else {
            o25Var = null;
        }
        if (o25Var != null) {
            v43 v43Var = o25.k;
            o25[] o25VarArr = this.a;
            int binarySearch = Arrays.binarySearch(o25VarArr, o25Var, v43Var);
            if (binarySearch >= 0 && o25VarArr[binarySearch] == o25Var) {
                return binarySearch;
            }
            for (int i = 0; i < o25VarArr.length; i++) {
                if (o25VarArr[i].a == o25Var.a) {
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
