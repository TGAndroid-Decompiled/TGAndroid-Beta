package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class bc1 implements cc1 {
    public final byte a;
    public final Object b;

    public bc1(Object obj, byte b) {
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
                ((fv4) obj).invoke(th);
                return;
            default:
                ((or3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((fv4) obj).getClass().getSimpleName() + '@' + ub3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((or3) obj) + ']';
        }
    }
}
