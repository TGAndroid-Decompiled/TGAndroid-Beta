package defpackage;
public abstract class fua {
    public static final int a = 0;

    static {
        Object xh9Var;
        Object xh9Var2;
        Exception exc = new Exception();
        String simpleName = h8d.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            xh9Var = qf0.class.getCanonicalName();
        } catch (Throwable th) {
            xh9Var = new xh9(th);
        }
        if (yh9.a(xh9Var) != null) {
            xh9Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        String str = (String) xh9Var;
        try {
            xh9Var2 = fua.class.getCanonicalName();
        } catch (Throwable th2) {
            xh9Var2 = new xh9(th2);
        }
        if (yh9.a(xh9Var2) != null) {
            xh9Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str2 = (String) xh9Var2;
    }
}
