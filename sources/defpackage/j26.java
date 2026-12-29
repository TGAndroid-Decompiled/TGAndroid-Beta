package defpackage;

import java.util.concurrent.CancellationException;
public final class j26 extends CancellationException {
    public final transient i26 a;

    public j26(String str, Throwable th, i26 i26Var) {
        super(str);
        this.a = i26Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof j26) {
                j26 j26Var = (j26) obj;
                if (!vy5.a(j26Var.getMessage(), getMessage()) || !vy5.a(j26Var.a, this.a) || !vy5.a(j26Var.getCause(), getCause())) {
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
