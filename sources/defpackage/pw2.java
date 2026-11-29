package defpackage;

import android.database.ContentObserver;
import org.telegram.messenger.Utilities;
public final class pw2 extends ContentObserver {
    public final kd a;
    public final rw2 b;

    public pw2(rw2 rw2Var) {
        super(null);
        this.b = rw2Var;
        this.a = new kd((byte) 26);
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
