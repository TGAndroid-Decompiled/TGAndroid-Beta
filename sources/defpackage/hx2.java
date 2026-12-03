package defpackage;

import android.database.ContentObserver;
import org.telegram.messenger.Utilities;
public final class hx2 extends ContentObserver {
    public final sc a;
    public final jx2 b;

    public hx2(jx2 jx2Var) {
        super(null);
        this.b = jx2Var;
        this.a = new sc((byte) 26);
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
