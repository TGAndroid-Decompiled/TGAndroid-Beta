package defpackage;
public final class r16 extends u2 {
    public static final r16 e = new r16(new Object[0]);
    public final Object[] d;

    public r16(Object[] objArr) {
        super(objArr.length, 0);
        this.d = objArr;
    }

    @Override
    public final Object a(int i) {
        return this.d[i];
    }
}
