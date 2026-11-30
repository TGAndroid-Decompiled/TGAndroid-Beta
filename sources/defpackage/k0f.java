package defpackage;
public abstract class k0f {
    public static final qg9 a(Throwable th) {
        th.getClass();
        return new qg9(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof qg9)) {
            return;
        }
        throw ((qg9) obj).a;
    }
}
