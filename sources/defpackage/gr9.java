package defpackage;
public final class gr9 extends n16 {
    public static final Object[] r;
    public static final gr9 s;
    public final transient Object[] d;
    public final transient int e;
    public final transient Object[] f;
    public final transient int h;
    public final transient int n;

    static {
        Object[] objArr = new Object[0];
        r = objArr;
        s = new gr9(0, 0, 0, objArr, objArr);
    }

    public gr9(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.d = objArr;
        this.e = i;
        this.f = objArr2;
        this.h = i2;
        this.n = i3;
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f;
            if (objArr.length != 0) {
                int b = tcf.b(obj);
                while (true) {
                    int i = b & this.h;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    b = i + 1;
                }
            }
        }
        return false;
    }

    @Override
    public final int g(int i, Object[] objArr) {
        Object[] objArr2 = this.d;
        int i2 = this.n;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override
    public final Object[] h() {
        return this.d;
    }

    @Override
    public final int hashCode() {
        return this.e;
    }

    @Override
    public final int k() {
        return this.n;
    }

    @Override
    public final int l() {
        return 0;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final fvc iterator() {
        return c().listIterator(0);
    }

    @Override
    public final b16 r() {
        return b16.o(this.n, this.d);
    }

    @Override
    public final int size() {
        return this.n;
    }
}
