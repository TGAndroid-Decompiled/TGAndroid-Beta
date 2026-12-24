package defpackage;
public final class p16 extends v2 {
    public static final p16 e = new p16(new Object[0]);
    public final Object[] d;

    public p16(Object[] objArr) {
        super(objArr.length, 0);
        this.d = objArr;
    }

    @Override
    public final Object a(int i) {
        return this.d[i];
    }
}
