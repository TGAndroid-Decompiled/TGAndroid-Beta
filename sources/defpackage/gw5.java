package defpackage;

import java.util.concurrent.CancellationException;
public final class gw5 extends CancellationException {
    public final transient fw5 a;

    public gw5(String str, Throwable th, fw5 fw5Var) {
        super(str);
        this.a = fw5Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof gw5) {
                gw5 gw5Var = (gw5) obj;
                if (!us5.a(gw5Var.getMessage(), getMessage()) || !us5.a(gw5Var.a, this.a) || !us5.a(gw5Var.getCause(), getCause())) {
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
