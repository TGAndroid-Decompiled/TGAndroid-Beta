package defpackage;

import android.database.ContentObserver;
import org.telegram.messenger.Utilities;
public final class nx2 extends ContentObserver {
    public final uc a;
    public final px2 b;

    public nx2(px2 px2Var) {
        super(null);
        this.b = px2Var;
        this.a = new uc((byte) 26);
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
