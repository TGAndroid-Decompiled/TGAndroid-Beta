package defpackage;
public abstract class p9b {
    public static final int a = 0;

    static {
        Object ov9Var;
        Object ov9Var2;
        Exception exc = new Exception();
        String simpleName = bbf.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            ov9Var = hi0.class.getCanonicalName();
        } catch (Throwable th) {
            ov9Var = new ov9(th);
        }
        if (pv9.a(ov9Var) != null) {
            ov9Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        String str = (String) ov9Var;
        try {
            ov9Var2 = p9b.class.getCanonicalName();
        } catch (Throwable th2) {
            ov9Var2 = new ov9(th2);
        }
        if (pv9.a(ov9Var2) != null) {
            ov9Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str2 = (String) ov9Var2;
    }
}
