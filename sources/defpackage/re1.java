package defpackage;

import android.database.ContentObserver;
import android.os.Handler;
public final class re1 extends ContentObserver {
    public final byte a;

    public re1(Handler handler, byte b) {
        super(handler);
        this.a = b;
    }

    @Override
    public final void onChange(boolean z) {
        switch (this.a) {
            case 0:
                up.E(up.h());
                return;
            default:
                vui.e.set(true);
                return;
        }
    }
}
