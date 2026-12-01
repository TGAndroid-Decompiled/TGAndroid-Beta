package defpackage;

import java.util.concurrent.CancellationException;
public final class hy5 extends CancellationException {
    public final transient gy5 a;

    public hy5(String str, Throwable th, gy5 gy5Var) {
        super(str);
        this.a = gy5Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof hy5) {
                hy5 hy5Var = (hy5) obj;
                if (!uu5.a(hy5Var.getMessage(), getMessage()) || !uu5.a(hy5Var.a, this.a) || !uu5.a(hy5Var.getCause(), getCause())) {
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
