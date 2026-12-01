package defpackage;

import android.database.ContentObserver;
import android.os.Handler;
public final class de1 extends ContentObserver {
    public final byte a;

    public de1(Handler handler, byte b) {
        super(handler);
        this.a = b;
    }

    @Override
    public final void onChange(boolean z) {
        switch (this.a) {
            case 0:
                fo.C(fo.g());
                return;
            default:
                yrf.e.set(true);
                return;
        }
    }
}
