package defpackage;

import android.database.ContentObserver;
import android.os.Handler;
public final class pe1 extends ContentObserver {
    public final byte a;

    public pe1(Handler handler, byte b) {
        super(handler);
        this.a = b;
    }

    @Override
    public final void onChange(boolean z) {
        switch (this.a) {
            case 0:
                so.C(so.g());
                return;
            default:
                ysf.e.set(true);
                return;
        }
    }
}
