package defpackage;

import java.util.concurrent.CancellationException;
public final class g26 extends CancellationException {
    public final transient f26 a;

    public g26(String str, Throwable th, f26 f26Var) {
        super(str);
        this.a = f26Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof g26) {
                g26 g26Var = (g26) obj;
                if (!ry5.a(g26Var.getMessage(), getMessage()) || !ry5.a(g26Var.a, this.a) || !ry5.a(g26Var.getCause(), getCause())) {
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
