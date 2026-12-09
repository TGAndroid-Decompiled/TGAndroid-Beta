package defpackage;
public abstract class nne {
    public static final void a(tz2 tz2Var, Throwable th) {
        try {
            yk ykVar = (yk) tz2Var.get(dl5.b);
            if (ykVar != null) {
                ykVar.c(th);
            } else {
                ine.a(tz2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                ute.a(runtimeException, th);
                th = runtimeException;
            }
            ine.a(tz2Var, th);
        }
    }
}
