package defpackage;

import android.database.ContentObserver;
import org.telegram.messenger.Utilities;
public final class ez2 extends ContentObserver {
    public final vc a;
    public final gz2 b;

    public ez2(gz2 gz2Var) {
        super(null);
        this.b = gz2Var;
        this.a = new vc((byte) 26);
    }

    @Override
    public final boolean deliverSelfNotifications() {
        return false;
    }

    @Override
    public final void onChange(boolean z) {
        super.onChange(z);
        synchronized (this.b.f) {
            if (this.b.d) {
                return;
            }
            Utilities.e.a(this.a);
            Utilities.e.c(this.a, 500L);
        }
    }
}
