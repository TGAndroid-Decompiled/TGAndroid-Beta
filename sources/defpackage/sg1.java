package defpackage;

import android.database.ContentObserver;
import android.os.Handler;
public final class sg1 extends ContentObserver {
    public final byte a;

    public sg1(Handler handler, byte b) {
        super(handler);
        this.a = b;
    }

    @Override
    public final void onChange(boolean z) {
        switch (this.a) {
            case 0:
                hq.C(hq.g());
                return;
            default:
                t8g.e.set(true);
                return;
        }
    }
}
