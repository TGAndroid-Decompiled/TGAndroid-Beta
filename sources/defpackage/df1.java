package defpackage;

import android.database.ContentObserver;
import android.os.Handler;
public final class df1 extends ContentObserver {
    public final byte a;

    public df1(Handler handler, byte b) {
        super(handler);
        this.a = b;
    }

    @Override
    public final void onChange(boolean z) {
        switch (this.a) {
            case 0:
                gp.C(gp.g());
                return;
            default:
                ixf.e.set(true);
                return;
        }
    }
}
