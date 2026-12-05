package defpackage;
public abstract class e6f {
    public static final xk9 a(Throwable th) {
        th.getClass();
        return new xk9(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof xk9)) {
            return;
        }
        throw ((xk9) obj).a;
    }
}
