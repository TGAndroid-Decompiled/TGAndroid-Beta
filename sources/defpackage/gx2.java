package defpackage;

import android.database.ContentObserver;
import org.telegram.messenger.Utilities;
public final class gx2 extends ContentObserver {
    public final rc a;
    public final ix2 b;

    public gx2(ix2 ix2Var) {
        super(null);
        this.b = ix2Var;
        this.a = new rc((byte) 26);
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
            Utilities.e.d(this.a, 500L);
        }
    }
}
