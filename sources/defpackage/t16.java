package defpackage;

import java.util.concurrent.CancellationException;
public final class t16 extends CancellationException {
    public final transient s16 a;

    public t16(String str, Throwable th, s16 s16Var) {
        super(str);
        this.a = s16Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof t16) {
                t16 t16Var = (t16) obj;
                if (!ey5.a(t16Var.getMessage(), getMessage()) || !ey5.a(t16Var.a, this.a) || !ey5.a(t16Var.getCause(), getCause())) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        int i;
        String message = getMessage();
        message.getClass();
        int hashCode = (this.a.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        if (cause != null) {
            i = cause.hashCode();
        } else {
            i = 0;
        }
        return hashCode + i;
    }

    @Override
    public final String toString() {
        return super.toString() + "; job=" + this.a;
    }
}
