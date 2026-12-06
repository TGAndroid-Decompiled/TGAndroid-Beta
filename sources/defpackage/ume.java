package defpackage;
public abstract class ume {
    public static final void a(oz2 oz2Var, Throwable th) {
        try {
            sk skVar = (sk) oz2Var.get(zj5.b);
            if (skVar != null) {
                skVar.c(th);
            } else {
                pme.a(oz2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                bte.a(runtimeException, th);
                th = runtimeException;
            }
            pme.a(oz2Var, th);
        }
    }
}
