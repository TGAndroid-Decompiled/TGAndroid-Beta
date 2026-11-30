package defpackage;

import android.database.ContentObserver;
import org.telegram.messenger.Utilities;
public final class uv2 extends ContentObserver {
    public final kc a;
    public final wv2 b;

    public uv2(wv2 wv2Var) {
        super(null);
        this.b = wv2Var;
        this.a = new kc((byte) 26);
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
