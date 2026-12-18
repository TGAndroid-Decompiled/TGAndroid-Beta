package defpackage;

import java.util.concurrent.CancellationException;
public final class a76 extends CancellationException {
    public final transient z66 a;

    public a76(String str, Throwable th, z66 z66Var) {
        super(str);
        this.a = z66Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof a76) {
                a76 a76Var = (a76) obj;
                if (!j36.a(a76Var.getMessage(), getMessage()) || !j36.a(a76Var.a, this.a) || !j36.a(a76Var.getCause(), getCause())) {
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
