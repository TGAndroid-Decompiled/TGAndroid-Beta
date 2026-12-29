package defpackage;
public abstract class i0b {
    public static final int a = 0;

    static {
        Object bo9Var;
        Object bo9Var2;
        Exception exc = new Exception();
        String simpleName = f5g.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            bo9Var = oh0.class.getCanonicalName();
        } catch (Throwable th) {
            bo9Var = new bo9(th);
        }
        if (co9.a(bo9Var) != null) {
            bo9Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        String str = (String) bo9Var;
        try {
            bo9Var2 = i0b.class.getCanonicalName();
        } catch (Throwable th2) {
            bo9Var2 = new bo9(th2);
        }
        if (co9.a(bo9Var2) != null) {
            bo9Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str2 = (String) bo9Var2;
    }
}
