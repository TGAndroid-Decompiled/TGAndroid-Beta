package defpackage;

import java.util.concurrent.CancellationException;
public final class f86 extends CancellationException {
    public final transient e86 a;

    public f86(String str, Throwable th, e86 e86Var) {
        super(str);
        this.a = e86Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof f86) {
                f86 f86Var = (f86) obj;
                if (!n46.a(f86Var.getMessage(), getMessage()) || !n46.a(f86Var.a, this.a) || !n46.a(f86Var.getCause(), getCause())) {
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
