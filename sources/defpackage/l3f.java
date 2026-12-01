package defpackage;
public abstract class l3f {
    public static final bj9 a(Throwable th) {
        th.getClass();
        return new bj9(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof bj9)) {
            return;
        }
        throw ((bj9) obj).a;
    }
}
