package defpackage;

import android.database.ContentObserver;
import org.telegram.messenger.Utilities;
public final class nw2 extends ContentObserver {
    public final jc a;
    public final pw2 b;

    public nw2(pw2 pw2Var) {
        super(null);
        this.b = pw2Var;
        this.a = new jc((byte) 26);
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
