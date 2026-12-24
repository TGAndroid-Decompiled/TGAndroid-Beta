package defpackage;

import android.database.ContentObserver;
import org.telegram.messenger.Utilities;
public final class h03 extends ContentObserver {
    public final wd a;
    public final j03 b;

    public h03(j03 j03Var) {
        super(null);
        this.b = j03Var;
        this.a = new wd((byte) 26);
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
