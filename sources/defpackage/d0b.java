package defpackage;
public abstract class d0b {
    public static final int a = 0;

    static {
        Object bn9Var;
        Object bn9Var2;
        Exception exc = new Exception();
        String simpleName = ted.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            bn9Var = yg0.class.getCanonicalName();
        } catch (Throwable th) {
            bn9Var = new bn9(th);
        }
        if (dn9.a(bn9Var) != null) {
            bn9Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        String str = (String) bn9Var;
        try {
            bn9Var2 = d0b.class.getCanonicalName();
        } catch (Throwable th2) {
            bn9Var2 = new bn9(th2);
        }
        if (dn9.a(bn9Var2) != null) {
            bn9Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str2 = (String) bn9Var2;
    }
}
