package defpackage;
public abstract class jcf {
    public static final ap9 a(Throwable th) {
        th.getClass();
        return new ap9(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof ap9)) {
            return;
        }
        throw ((ap9) obj).a;
    }
}
