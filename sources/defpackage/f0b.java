package defpackage;
public abstract class f0b {
    public static final int a = 0;

    static {
        Object dn9Var;
        Object dn9Var2;
        Exception exc = new Exception();
        String simpleName = ved.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            dn9Var = yg0.class.getCanonicalName();
        } catch (Throwable th) {
            dn9Var = new dn9(th);
        }
        if (fn9.a(dn9Var) != null) {
            dn9Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        String str = (String) dn9Var;
        try {
            dn9Var2 = f0b.class.getCanonicalName();
        } catch (Throwable th2) {
            dn9Var2 = new dn9(th2);
        }
        if (fn9.a(dn9Var2) != null) {
            dn9Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str2 = (String) dn9Var2;
    }
}
