package defpackage;
public final class npe implements k68 {
    public static final npe a = new Object();

    static {
        bxb.w(u9e.i(tbe.class, new lae(1)));
    }

    @Override
    public final void a(Object obj, Object obj2) {
        if (obj == null) {
            l68 l68Var = (l68) obj2;
            throw null;
        }
        throw new ClassCastException();
    }
}
