package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class od1 implements pd1 {
    public final byte a;
    public final Object b;

    public od1(Object obj, byte b) {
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
                ((w05) obj).invoke(th);
                return;
            default:
                ((uv3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((w05) obj).getClass().getSimpleName() + '@' + ie3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((uv3) obj) + ']';
        }
    }
}
