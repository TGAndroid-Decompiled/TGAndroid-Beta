package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class sa1 implements ta1 {
    public final byte a;
    public final Object b;

    public sa1(Object obj, byte b) {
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
                ((ws4) obj).invoke(th);
                return;
            default:
                ((rp3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((ws4) obj).getClass().getSimpleName() + '@' + x93.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((rp3) obj) + ']';
        }
    }
}
