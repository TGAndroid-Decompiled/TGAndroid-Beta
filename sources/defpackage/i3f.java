package defpackage;
public abstract class i3f {
    public static final yi9 a(Throwable th) {
        th.getClass();
        return new yi9(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof yi9)) {
            return;
        }
        throw ((yi9) obj).a;
    }
}
