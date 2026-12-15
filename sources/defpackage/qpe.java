package defpackage;
public abstract class qpe {
    public static final void a(d03 d03Var, Throwable th) {
        try {
            yk ykVar = (yk) d03Var.get(zl5.b);
            if (ykVar != null) {
                ykVar.c(th);
            } else {
                ipe.a(d03Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                uve.a(runtimeException, th);
                th = runtimeException;
            }
            ipe.a(d03Var, th);
        }
    }
}
