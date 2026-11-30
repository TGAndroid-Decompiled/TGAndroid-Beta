package defpackage;

import java.util.concurrent.CancellationException;
public final class jx5 extends CancellationException {
    public final transient ix5 a;

    public jx5(String str, Throwable th, ix5 ix5Var) {
        super(str);
        this.a = ix5Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof jx5) {
                jx5 jx5Var = (jx5) obj;
                if (!xt5.a(jx5Var.getMessage(), getMessage()) || !xt5.a(jx5Var.a, this.a) || !xt5.a(jx5Var.getCause(), getCause())) {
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
