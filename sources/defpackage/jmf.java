package defpackage;
public abstract class jmf {
    public static final tv9 a(Throwable th) {
        th.getClass();
        return new tv9(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof tv9)) {
            return;
        }
        throw ((tv9) obj).a;
    }
}
