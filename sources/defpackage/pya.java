package defpackage;
public abstract class pya {
    public static final int a = 0;

    static {
        Object ul9Var;
        Object ul9Var2;
        Exception exc = new Exception();
        String simpleName = pcd.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            ul9Var = yg0.class.getCanonicalName();
        } catch (Throwable th) {
            ul9Var = new ul9(th);
        }
        if (vl9.a(ul9Var) != null) {
            ul9Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        String str = (String) ul9Var;
        try {
            ul9Var2 = pya.class.getCanonicalName();
        } catch (Throwable th2) {
            ul9Var2 = new ul9(th2);
        }
        if (vl9.a(ul9Var2) != null) {
            ul9Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str2 = (String) ul9Var2;
    }
}
