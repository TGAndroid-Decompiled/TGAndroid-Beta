package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class aw4 extends AbstractList implements RandomAccess {
    public final kv4[] a;
    public final eo3 b;

    public aw4(kv4[] kv4VarArr, eo3 eo3Var) {
        this.a = kv4VarArr;
        this.b = eo3Var;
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
        kv4 kv4Var;
        if (obj instanceof rr6) {
            kv4Var = this.b.J((rr6) obj);
        } else {
            kv4Var = null;
        }
        if (kv4Var != null) {
            i13 i13Var = kv4.k;
            kv4[] kv4VarArr = this.a;
            int binarySearch = Arrays.binarySearch(kv4VarArr, kv4Var, i13Var);
            if (binarySearch >= 0 && kv4VarArr[binarySearch] == kv4Var) {
                return binarySearch;
            }
            for (int i = 0; i < kv4VarArr.length; i++) {
                if (kv4VarArr[i].a == kv4Var.a) {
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
