package defpackage;

import android.database.ContentObserver;
import org.telegram.messenger.Utilities;
public final class fx2 extends ContentObserver {
    public final sd a;
    public final hx2 b;

    public fx2(hx2 hx2Var) {
        super(null);
        this.b = hx2Var;
        this.a = new sd((byte) 25);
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
