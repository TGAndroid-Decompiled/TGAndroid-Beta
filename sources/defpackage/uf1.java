package defpackage;

import android.database.ContentObserver;
import android.os.Handler;
public final class uf1 extends ContentObserver {
    public final byte a;

    public uf1(Handler handler, byte b) {
        super(handler);
        this.a = b;
    }

    @Override
    public final void onChange(boolean z) {
        switch (this.a) {
            case 0:
                hp.C(hp.g());
                return;
            default:
                q7g.e.set(true);
                return;
        }
    }
}
