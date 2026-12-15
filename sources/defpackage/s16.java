package defpackage;

import java.util.concurrent.CancellationException;
public final class s16 extends CancellationException {
    public final transient r16 a;

    public s16(String str, Throwable th, r16 r16Var) {
        super(str);
        this.a = r16Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof s16) {
                s16 s16Var = (s16) obj;
                if (!dy5.a(s16Var.getMessage(), getMessage()) || !dy5.a(s16Var.a, this.a) || !dy5.a(s16Var.getCause(), getCause())) {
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
