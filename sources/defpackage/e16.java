package defpackage;
public final class e16 extends v2 {
    public static final e16 e = new e16(new Object[0]);
    public final Object[] d;

    public e16(Object[] objArr) {
        super(objArr.length, 0);
        this.d = objArr;
    }

    @Override
    public final Object a(int i) {
        return this.d[i];
    }
}
