package defpackage;

import java.util.Iterator;
public final class gxe extends sue {
    public static final Object[] I;
    public static final gxe J;
    public final transient int H;
    public final transient Object[] s;
    public final transient int w;
    public final transient Object[] x;
    public final transient int y;

    static {
        Object[] objArr = new Object[0];
        I = objArr;
        J = new gxe(0, 0, 0, objArr, objArr);
    }

    public gxe(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super((byte) 5);
        this.s = objArr;
        this.w = i;
        this.x = objArr2;
        this.y = i2;
        this.H = i3;
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.x;
            if (objArr.length != 0) {
                int a = ssf.a(obj.hashCode());
                while (true) {
                    int i = a & this.y;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    a = i + 1;
                }
            }
        }
        return false;
    }

    @Override
    public final int hashCode() {
        return this.w;
    }

    @Override
    public final Iterator iterator() {
        vte vteVar = this.n;
        if (vteVar == null) {
            vteVar = vte.z(this.H, this.s);
            this.n = vteVar;
        }
        return vteVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        Object[] objArr2 = this.s;
        int i = this.H;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override
    public final int q() {
        return this.H;
    }

    @Override
    public final int s() {
        return 0;
    }

    @Override
    public final int size() {
        return this.H;
    }

    @Override
    public final Object[] x() {
        return this.s;
    }
}
