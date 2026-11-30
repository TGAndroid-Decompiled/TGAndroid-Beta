package defpackage;
public final class pv5 extends v2 {
    public static final pv5 e = new pv5(new Object[0]);
    public final Object[] d;

    public pv5(Object[] objArr) {
        super(objArr.length, 0);
        this.d = objArr;
    }

    @Override
    public final Object a(int i) {
        return this.d[i];
    }
}
