package defpackage;

import java.util.concurrent.CancellationException;
public final class dz5 extends CancellationException {
    public final transient cz5 a;

    public dz5(String str, Throwable th, cz5 cz5Var) {
        super(str);
        this.a = cz5Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof dz5) {
                dz5 dz5Var = (dz5) obj;
                if (!qv5.a(dz5Var.getMessage(), getMessage()) || !qv5.a(dz5Var.a, this.a) || !qv5.a(dz5Var.getCause(), getCause())) {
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
