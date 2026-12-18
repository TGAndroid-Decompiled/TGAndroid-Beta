package defpackage;
public abstract class c1f {
    public static final void a(i13 i13Var, Throwable th) {
        try {
            zk zkVar = (zk) i13Var.get(bt7.a);
            if (zkVar != null) {
                zkVar.c(th);
            } else {
                r0f.a(i13Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                v6f.a(runtimeException, th);
                th = runtimeException;
            }
            r0f.a(i13Var, th);
        }
    }
}
