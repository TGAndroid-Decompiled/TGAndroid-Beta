package defpackage;

import android.database.ContentObserver;
import android.os.Handler;
public final class ug1 extends ContentObserver {
    public final byte a;

    public ug1(Handler handler, byte b) {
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
                cag.e.set(true);
                return;
        }
    }
}
