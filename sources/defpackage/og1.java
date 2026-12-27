package defpackage;

import android.database.ContentObserver;
import android.os.Handler;
public final class og1 extends ContentObserver {
    public final byte a;

    public og1(Handler handler, byte b) {
        super(handler);
        this.a = b;
    }

    @Override
    public final void onChange(boolean z) {
        switch (this.a) {
            case 0:
                fq.C(fq.g());
                return;
            default:
                jth.e.set(true);
                return;
        }
    }
}
