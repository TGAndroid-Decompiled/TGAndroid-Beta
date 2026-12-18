package defpackage;
public final class i66 extends u2 {
    public static final i66 e = new i66(new Object[0]);
    public final Object[] d;

    public i66(Object[] objArr) {
        super(objArr.length, 0);
        this.d = objArr;
    }

    @Override
    public final Object a(int i) {
        return this.d[i];
    }
}
