package defpackage;
public abstract class c0b {
    public static final int a = 0;

    static {
        Object an9Var;
        Object an9Var2;
        Exception exc = new Exception();
        String simpleName = red.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            an9Var = yg0.class.getCanonicalName();
        } catch (Throwable th) {
            an9Var = new an9(th);
        }
        if (cn9.a(an9Var) != null) {
            an9Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        String str = (String) an9Var;
        try {
            an9Var2 = c0b.class.getCanonicalName();
        } catch (Throwable th2) {
            an9Var2 = new an9(th2);
        }
        if (cn9.a(an9Var2) != null) {
            an9Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str2 = (String) an9Var2;
    }
}
