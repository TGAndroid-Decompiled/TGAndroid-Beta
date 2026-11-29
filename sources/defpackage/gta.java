package defpackage;
public abstract class gta {
    public static final int a = 0;

    static {
        Object ah9Var;
        Object ah9Var2;
        Exception exc = new Exception();
        String simpleName = b7d.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            ah9Var = qg0.class.getCanonicalName();
        } catch (Throwable th) {
            ah9Var = new ah9(th);
        }
        if (bh9.a(ah9Var) != null) {
            ah9Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        String str = (String) ah9Var;
        try {
            ah9Var2 = gta.class.getCanonicalName();
        } catch (Throwable th2) {
            ah9Var2 = new ah9(th2);
        }
        if (bh9.a(ah9Var2) != null) {
            ah9Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str2 = (String) ah9Var2;
    }
}
