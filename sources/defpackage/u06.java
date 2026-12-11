package defpackage;

import java.util.concurrent.CancellationException;
public final class u06 extends CancellationException {
    public final transient t06 a;

    public u06(String str, Throwable th, t06 t06Var) {
        super(str);
        this.a = t06Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof u06) {
                u06 u06Var = (u06) obj;
                if (!fx5.a(u06Var.getMessage(), getMessage()) || !fx5.a(u06Var.a, this.a) || !fx5.a(u06Var.getCause(), getCause())) {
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
