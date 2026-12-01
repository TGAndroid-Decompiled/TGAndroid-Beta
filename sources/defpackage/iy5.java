package defpackage;

import java.util.concurrent.CancellationException;
public final class iy5 extends CancellationException {
    public final transient hy5 a;

    public iy5(String str, Throwable th, hy5 hy5Var) {
        super(str);
        this.a = hy5Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof iy5) {
                iy5 iy5Var = (iy5) obj;
                if (!vu5.a(iy5Var.getMessage(), getMessage()) || !vu5.a(iy5Var.a, this.a) || !vu5.a(iy5Var.getCause(), getCause())) {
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
