package defpackage;

import java.util.concurrent.CancellationException;
public final class v16 extends CancellationException {
    public final transient u16 a;

    public v16(String str, Throwable th, u16 u16Var) {
        super(str);
        this.a = u16Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof v16) {
                v16 v16Var = (v16) obj;
                if (!gy5.a(v16Var.getMessage(), getMessage()) || !gy5.a(v16Var.a, this.a) || !gy5.a(v16Var.getCause(), getCause())) {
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
