package defpackage;

import android.database.ContentObserver;
import android.os.Handler;
public final class af1 extends ContentObserver {
    public final byte a;

    public af1(Handler handler, byte b) {
        super(handler);
        this.a = b;
    }

    @Override
    public final void onChange(boolean z) {
        switch (this.a) {
            case 0:
                fp.C(fp.g());
                return;
            default:
                mvf.e.set(true);
                return;
        }
    }
}
