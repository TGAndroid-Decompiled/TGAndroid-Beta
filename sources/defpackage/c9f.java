package defpackage;
public abstract class c9f {
    public static final bn9 a(Throwable th) {
        th.getClass();
        return new bn9(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof bn9)) {
            return;
        }
        throw ((bn9) obj).a;
    }
}
