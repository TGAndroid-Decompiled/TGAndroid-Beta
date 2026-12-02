package defpackage;

import java.util.concurrent.CancellationException;
public final class cz5 extends CancellationException {
    public final transient bz5 a;

    public cz5(String str, Throwable th, bz5 bz5Var) {
        super(str);
        this.a = bz5Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof cz5) {
                cz5 cz5Var = (cz5) obj;
                if (!pv5.a(cz5Var.getMessage(), getMessage()) || !pv5.a(cz5Var.a, this.a) || !pv5.a(cz5Var.getCause(), getCause())) {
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
