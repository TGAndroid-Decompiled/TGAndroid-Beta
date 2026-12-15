package defpackage;

import java.util.concurrent.CancellationException;
public final class q16 extends CancellationException {
    public final transient p16 a;

    public q16(String str, Throwable th, p16 p16Var) {
        super(str);
        this.a = p16Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof q16) {
                q16 q16Var = (q16) obj;
                if (!by5.a(q16Var.getMessage(), getMessage()) || !by5.a(q16Var.a, this.a) || !by5.a(q16Var.getCause(), getCause())) {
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
