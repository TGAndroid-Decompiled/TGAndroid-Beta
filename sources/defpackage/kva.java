package defpackage;
public abstract class kva {
    public static final int a = 0;

    static {
        Object bj9Var;
        Object bj9Var2;
        Exception exc = new Exception();
        String simpleName = l9d.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            bj9Var = ag0.class.getCanonicalName();
        } catch (Throwable th) {
            bj9Var = new bj9(th);
        }
        if (cj9.a(bj9Var) != null) {
            bj9Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        String str = (String) bj9Var;
        try {
            bj9Var2 = kva.class.getCanonicalName();
        } catch (Throwable th2) {
            bj9Var2 = new bj9(th2);
        }
        if (cj9.a(bj9Var2) != null) {
            bj9Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str2 = (String) bj9Var2;
    }
}
