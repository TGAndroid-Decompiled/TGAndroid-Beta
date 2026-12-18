package defpackage;
public final class the extends nhe {
    public static final the e = new the(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public the(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override
    public final int f(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override
    public final int g() {
        return this.d;
    }

    @Override
    public final Object get(int i) {
        bsf.a(i, this.d);
        Object obj = this.c[i];
        obj.getClass();
        return obj;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final Object[] l() {
        return this.c;
    }

    @Override
    public final int size() {
        return this.d;
    }
}
