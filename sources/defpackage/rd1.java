package defpackage;

import android.database.ContentObserver;
import android.os.Handler;
public final class rd1 extends ContentObserver {
    public final byte a;

    public rd1(Handler handler, byte b) {
        super(handler);
        this.a = b;
    }

    @Override
    public final void onChange(boolean z) {
        switch (this.a) {
            case 0:
                go.C(go.g());
                return;
            default:
                vqf.e.set(true);
                return;
        }
    }
}
