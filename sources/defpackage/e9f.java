package defpackage;
public abstract class e9f {
    public static final dn9 a(Throwable th) {
        th.getClass();
        return new dn9(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof dn9)) {
            return;
        }
        throw ((dn9) obj).a;
    }
}
