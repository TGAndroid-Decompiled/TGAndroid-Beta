package defpackage;
public abstract class j4f {
    public static final qj9 a(Throwable th) {
        th.getClass();
        return new qj9(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof qj9)) {
            return;
        }
        throw ((qj9) obj).a;
    }
}
