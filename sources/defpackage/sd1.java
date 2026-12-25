package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class sd1 implements td1 {
    public final byte a;
    public final Object b;

    public sd1(Object obj, byte b) {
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
                ((a15) obj).invoke(th);
                return;
            default:
                ((yv3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((a15) obj).getClass().getSimpleName() + '@' + oe3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((yv3) obj) + ']';
        }
    }
}
