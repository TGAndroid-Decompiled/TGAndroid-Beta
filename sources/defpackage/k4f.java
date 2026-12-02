package defpackage;
public abstract class k4f {
    public static final rj9 a(Throwable th) {
        th.getClass();
        return new rj9(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof rj9)) {
            return;
        }
        throw ((rj9) obj).a;
    }
}
