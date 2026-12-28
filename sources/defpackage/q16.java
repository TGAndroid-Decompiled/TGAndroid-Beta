package defpackage;
public final class q16 extends u2 {
    public static final q16 e = new q16(new Object[0]);
    public final Object[] d;

    public q16(Object[] objArr) {
        super(objArr.length, 0);
        this.d = objArr;
    }

    @Override
    public final Object a(int i) {
        return this.d[i];
    }
}
