package defpackage;

import java.util.concurrent.CancellationException;
public final class bz5 extends CancellationException {
    public final transient az5 a;

    public bz5(String str, Throwable th, az5 az5Var) {
        super(str);
        this.a = az5Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof bz5) {
                bz5 bz5Var = (bz5) obj;
                if (!ov5.a(bz5Var.getMessage(), getMessage()) || !ov5.a(bz5Var.a, this.a) || !ov5.a(bz5Var.getCause(), getCause())) {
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
