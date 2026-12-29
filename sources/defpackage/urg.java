package defpackage;

import java.util.Iterator;
public final class urg extends mog {
    public static final Object[] I;
    public static final urg J;
    public final transient int H;
    public final transient Object[] s;
    public final transient int w;
    public final transient Object[] x;
    public final transient int y;

    static {
        Object[] objArr = new Object[0];
        I = objArr;
        J = new urg(0, 0, 0, objArr, objArr);
    }

    public urg(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super((byte) 4);
        this.s = objArr;
        this.w = i;
        this.x = objArr2;
        this.y = i2;
        this.H = i3;
    }

    @Override
    public final xng B() {
        return xng.A(this.H, this.s);
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.x;
            if (objArr.length != 0) {
                int rotateLeft = (int) (Integer.rotateLeft((int) (obj.hashCode() * (-862048943)), 15) * 461845907);
                while (true) {
                    int i = rotateLeft & this.y;
                    Object obj2 = objArr[i];
                    if (obj2 != null) {
                        if (obj2.equals(obj)) {
                            return true;
                        }
                        rotateLeft = i + 1;
                    } else {
                        return false;
                    }
                }
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    @Override
    public final int hashCode() {
        return this.w;
    }

    @Override
    public final Iterator iterator() {
        return A().listIterator(0);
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
    public final s8f u() {
        return A().listIterator(0);
    }

    @Override
    public final Object[] v() {
        return this.s;
    }
}
