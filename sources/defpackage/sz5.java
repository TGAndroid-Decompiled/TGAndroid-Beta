package defpackage;

import java.util.concurrent.CancellationException;
public final class sz5 extends CancellationException {
    public final transient rz5 a;

    public sz5(String str, Throwable th, rz5 rz5Var) {
        super(str);
        this.a = rz5Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof sz5) {
                sz5 sz5Var = (sz5) obj;
                if (!dw5.a(sz5Var.getMessage(), getMessage()) || !dw5.a(sz5Var.a, this.a) || !dw5.a(sz5Var.getCause(), getCause())) {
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
