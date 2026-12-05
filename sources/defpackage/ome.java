package defpackage;
public abstract class ome {
    public static final void a(jz2 jz2Var, Throwable th) {
        try {
            mk mkVar = (mk) jz2Var.get(tj5.b);
            if (mkVar != null) {
                mkVar.c(th);
            } else {
                jme.a(jz2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                wse.a(runtimeException, th);
                th = runtimeException;
            }
            jme.a(jz2Var, th);
        }
    }
}
