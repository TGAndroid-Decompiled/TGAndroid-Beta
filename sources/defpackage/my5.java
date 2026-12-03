package defpackage;
public final class my5 extends v2 {
    public static final my5 e = new my5(new Object[0]);
    public final Object[] d;

    public my5(Object[] objArr) {
        super(objArr.length, 0);
        this.d = objArr;
    }

    @Override
    public final Object a(int i) {
        return this.d[i];
    }
}
