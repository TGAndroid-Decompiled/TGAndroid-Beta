package defpackage;
public final class c16 extends v2 {
    public static final c16 e = new c16(new Object[0]);
    public final Object[] d;

    public c16(Object[] objArr) {
        super(objArr.length, 0);
        this.d = objArr;
    }

    @Override
    public final Object a(int i) {
        return this.d[i];
    }
}
