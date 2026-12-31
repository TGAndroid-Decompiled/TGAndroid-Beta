package defpackage;

import android.database.ContentObserver;
import org.telegram.messenger.Utilities;
public final class sv2 extends ContentObserver {
    public final ud a;
    public final uv2 b;

    public sv2(uv2 uv2Var) {
        super(null);
        this.b = uv2Var;
        this.a = new ud((byte) 25);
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
