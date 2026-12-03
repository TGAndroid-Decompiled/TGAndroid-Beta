package defpackage;

import android.database.ContentObserver;
import android.os.Handler;
public final class qe1 extends ContentObserver {
    public final byte a;

    public qe1(Handler handler, byte b) {
        super(handler);
        this.a = b;
    }

    @Override
    public final void onChange(boolean z) {
        switch (this.a) {
            case 0:
                to.C(to.g());
                return;
            default:
                xsf.e.set(true);
                return;
        }
    }
}
