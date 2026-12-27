package defpackage;

import java.util.concurrent.CancellationException;
public final class a86 extends CancellationException {
    public final transient z76 a;

    public a86(String str, Throwable th, z76 z76Var) {
        super(str);
        this.a = z76Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof a86) {
                a86 a86Var = (a86) obj;
                if (!i46.a(a86Var.getMessage(), getMessage()) || !i46.a(a86Var.a, this.a) || !i46.a(a86Var.getCause(), getCause())) {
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
