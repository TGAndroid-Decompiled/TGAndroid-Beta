package defpackage;
public abstract class gpe {
    public static final void a(d03 d03Var, Throwable th) {
        try {
            yk ykVar = (yk) d03Var.get(xl5.b);
            if (ykVar != null) {
                ykVar.c(th);
            } else {
                yoe.a(d03Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                kve.a(runtimeException, th);
                th = runtimeException;
            }
            yoe.a(d03Var, th);
        }
    }
}
