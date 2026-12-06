package defpackage;
public final class bz5 extends v2 {
    public static final bz5 e = new bz5(new Object[0]);
    public final Object[] d;

    public bz5(Object[] objArr) {
        super(objArr.length, 0);
        this.d = objArr;
    }

    @Override
    public final Object a(int i) {
        return this.d[i];
    }
}
