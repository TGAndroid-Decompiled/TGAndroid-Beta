package defpackage;
public abstract class tie {
    public static final void a(xx2 xx2Var, Throwable th) {
        try {
            ek ekVar = (ek) xx2Var.get(sh5.b);
            if (ekVar != null) {
                ekVar.c(th);
            } else {
                nie.a(xx2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                epe.a(runtimeException, th);
                th = runtimeException;
            }
            nie.a(xx2Var, th);
        }
    }
}
