package defpackage;
public final class b16 extends v2 {
    public static final b16 e = new b16(new Object[0]);
    public final Object[] d;

    public b16(Object[] objArr) {
        super(objArr.length, 0);
        this.d = objArr;
    }

    @Override
    public final Object a(int i) {
        return this.d[i];
    }
}
