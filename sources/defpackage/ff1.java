package defpackage;

import android.database.ContentObserver;
import android.os.Handler;
public final class ff1 extends ContentObserver {
    public final byte a;

    public ff1(Handler handler, byte b) {
        super(handler);
        this.a = b;
    }

    @Override
    public final void onChange(boolean z) {
        switch (this.a) {
            case 0:
                sp.C(sp.g());
                return;
            default:
                qji.e.set(true);
                return;
        }
    }
}
