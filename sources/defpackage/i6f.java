package defpackage;
public abstract class i6f {
    public static final il9 a(Throwable th) {
        th.getClass();
        return new il9(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof il9)) {
            return;
        }
        throw ((il9) obj).a;
    }
}
