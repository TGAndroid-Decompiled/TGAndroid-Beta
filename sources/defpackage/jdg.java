package defpackage;

import java.util.Iterator;
import java.util.Set;
public final class jdg extends edg implements Set, j$.util.Set {
    public static final Object[] w;
    public static final jdg x;
    public transient idg n;
    public final transient Object[] r;
    public final transient Object[] s;

    static {
        Object[] objArr = new Object[0];
        w = objArr;
        x = new jdg(objArr, objArr);
    }

    public jdg(Object[] objArr, Object[] objArr2) {
        super((byte) 0);
        this.r = objArr;
        this.s = objArr2;
    }

    @Override
    public final int c(Object[] objArr) {
        System.arraycopy(this.r, 0, objArr, 0, 0);
        return 0;
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj != null) {
            int length = this.s.length;
            return false;
        }
        return false;
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (set.size() == 0) {
                    if (containsAll(set)) {
                        return true;
                    }
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override
    public final int g() {
        return 0;
    }

    @Override
    public final int h() {
        return 0;
    }

    @Override
    public final int hashCode() {
        return 0;
    }

    @Override
    public final Iterator iterator() {
        idg idgVar = this.n;
        if (idgVar == null) {
            fdg fdgVar = hdg.n;
            idgVar = idg.s;
            this.n = idgVar;
        }
        return idgVar.listIterator(0);
    }

    @Override
    public final Object[] k() {
        return this.r;
    }

    @Override
    public final int size() {
        return 0;
    }
}
