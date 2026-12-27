package defpackage;
public final class i76 extends u2 {
    public static final i76 e = new i76(new Object[0]);
    public final Object[] d;

    public i76(Object[] objArr) {
        super(objArr.length, 0);
        this.d = objArr;
    }

    @Override
    public final Object a(int i) {
        return this.d[i];
    }
}
