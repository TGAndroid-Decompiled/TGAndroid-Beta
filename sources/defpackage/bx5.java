package defpackage;

import java.util.concurrent.CancellationException;
public final class bx5 extends CancellationException {
    public final transient ax5 a;

    public bx5(String str, Throwable th, ax5 ax5Var) {
        super(str);
        this.a = ax5Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof bx5) {
                bx5 bx5Var = (bx5) obj;
                if (!pt5.a(bx5Var.getMessage(), getMessage()) || !pt5.a(bx5Var.a, this.a) || !pt5.a(bx5Var.getCause(), getCause())) {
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
