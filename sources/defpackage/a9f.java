package defpackage;
public abstract class a9f {
    public static final an9 a(Throwable th) {
        th.getClass();
        return new an9(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof an9)) {
            return;
        }
        throw ((an9) obj).a;
    }
}
