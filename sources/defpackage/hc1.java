package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class hc1 implements ic1 {
    public final byte a;
    public final Object b;

    public hc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                return;
            case 1:
                ((xw4) obj).invoke(th);
                return;
            default:
                ((us3) obj).dispose();
                return;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) obj) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((xw4) obj).getClass().getSimpleName() + '@' + mb3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((us3) obj) + ']';
        }
    }
}
