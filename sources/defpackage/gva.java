package defpackage;
public abstract class gva {
    public static final int a = 0;

    static {
        Object yi9Var;
        Object yi9Var2;
        Exception exc = new Exception();
        String simpleName = h9d.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            yi9Var = ag0.class.getCanonicalName();
        } catch (Throwable th) {
            yi9Var = new yi9(th);
        }
        if (zi9.a(yi9Var) != null) {
            yi9Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        String str = (String) yi9Var;
        try {
            yi9Var2 = gva.class.getCanonicalName();
        } catch (Throwable th2) {
            yi9Var2 = new yi9(th2);
        }
        if (zi9.a(yi9Var2) != null) {
            yi9Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str2 = (String) yi9Var2;
    }
}
