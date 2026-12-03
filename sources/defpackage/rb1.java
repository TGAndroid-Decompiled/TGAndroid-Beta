package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class rb1 implements sb1 {
    public final byte a;
    public final Object b;

    public rb1(Object obj, byte b) {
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
                ((nu4) obj).invoke(th);
                return;
            default:
                ((gr3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((nu4) obj).getClass().getSimpleName() + '@' + lb3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((gr3) obj) + ']';
        }
    }
}
