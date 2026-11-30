package defpackage;
public abstract class pge {
    public static final void a(vx2 vx2Var, Throwable th) {
        try {
            dk dkVar = (dk) vx2Var.get(og5.b);
            if (dkVar != null) {
                dkVar.c(th);
            } else {
                jge.a(vx2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                hne.a(runtimeException, th);
                th = runtimeException;
            }
            jge.a(vx2Var, th);
        }
    }
}
