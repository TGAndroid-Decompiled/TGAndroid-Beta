package defpackage;

import android.database.ContentObserver;
import android.os.Handler;
public final class ve1 extends ContentObserver {
    public final byte a;

    public ve1(Handler handler, byte b) {
        super(handler);
        this.a = b;
    }

    @Override
    public final void onChange(boolean z) {
        switch (this.a) {
            case 0:
                yo.C(yo.g());
                return;
            default:
                tuf.e.set(true);
                return;
        }
    }
}
