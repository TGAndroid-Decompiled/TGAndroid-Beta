package defpackage;

import java.util.concurrent.CancellationException;
public final class i86 extends CancellationException {
    public final transient h86 a;

    public i86(String str, Throwable th, h86 h86Var) {
        super(str);
        this.a = h86Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof i86) {
                i86 i86Var = (i86) obj;
                if (!q46.a(i86Var.getMessage(), getMessage()) || !q46.a(i86Var.a, this.a) || !q46.a(i86Var.getCause(), getCause())) {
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
