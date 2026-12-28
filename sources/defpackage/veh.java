package defpackage;
public abstract class veh {
    public static final void a(hz2 hz2Var, Throwable th) {
        try {
            kl klVar = (kl) hz2Var.get(gn7.a);
            if (klVar != null) {
                klVar.d(th);
            } else {
                oeh.a(hz2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                dkh.a(runtimeException, th);
                th = runtimeException;
            }
            oeh.a(hz2Var, th);
        }
    }
}
