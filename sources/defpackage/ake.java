package defpackage;
public abstract class ake {
    public static final void a(qy2 qy2Var, Throwable th) {
        try {
            dk dkVar = (dk) qy2Var.get(qi5.b);
            if (dkVar != null) {
                dkVar.c(th);
            } else {
                vje.a(qy2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                hqe.a(runtimeException, th);
                th = runtimeException;
            }
            vje.a(qy2Var, th);
        }
    }
}
