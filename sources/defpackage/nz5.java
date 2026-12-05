package defpackage;

import java.util.concurrent.CancellationException;
public final class nz5 extends CancellationException {
    public final transient mz5 a;

    public nz5(String str, Throwable th, mz5 mz5Var) {
        super(str);
        this.a = mz5Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof nz5) {
                nz5 nz5Var = (nz5) obj;
                if (!yv5.a(nz5Var.getMessage(), getMessage()) || !yv5.a(nz5Var.a, this.a) || !yv5.a(nz5Var.getCause(), getCause())) {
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
