package defpackage;

import android.os.Handler;
import android.os.Looper;
public final class scd extends Handler {
    public scd(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
