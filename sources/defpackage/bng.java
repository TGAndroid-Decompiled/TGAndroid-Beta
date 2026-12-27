package defpackage;
public abstract class bng {
    public static final void a(c23 c23Var, Throwable th) {
        try {
            xl xlVar = (xl) c23Var.get(ju7.a);
            if (xlVar != null) {
                xlVar.d(th);
            } else {
                wmg.a(c23Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                qsg.a(runtimeException, th);
                th = runtimeException;
            }
            wmg.a(c23Var, th);
        }
    }
}
