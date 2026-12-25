package defpackage;
public abstract class blf {
    public static final tu9 a(Throwable th) {
        th.getClass();
        return new tu9(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof tu9)) {
            return;
        }
        throw ((tu9) obj).a;
    }
}
