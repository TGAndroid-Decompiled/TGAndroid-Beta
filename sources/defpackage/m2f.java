package defpackage;
public abstract class m2f {
    public static final void a(i23 i23Var, Throwable th) {
        try {
            zl zlVar = (zl) i23Var.get(zt7.a);
            if (zlVar != null) {
                zlVar.d(th);
            } else {
                h2f.a(i23Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                b8f.a(runtimeException, th);
                th = runtimeException;
            }
            h2f.a(i23Var, th);
        }
    }
}
