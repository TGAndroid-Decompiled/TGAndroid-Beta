package defpackage;
public abstract class e2f {
    public static final xh9 a(Throwable th) {
        th.getClass();
        return new xh9(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof xh9)) {
            return;
        }
        throw ((xh9) obj).a;
    }
}
