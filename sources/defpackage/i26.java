package defpackage;

import java.util.concurrent.CancellationException;
public final class i26 extends CancellationException {
    public final transient h26 a;

    public i26(String str, Throwable th, h26 h26Var) {
        super(str);
        this.a = h26Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof i26) {
                i26 i26Var = (i26) obj;
                if (!uy5.a(i26Var.getMessage(), getMessage()) || !uy5.a(i26Var.a, this.a) || !uy5.a(i26Var.getCause(), getCause())) {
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
