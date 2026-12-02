package defpackage;

import android.os.Handler;
import android.os.Looper;
public final class bgd extends Handler {
    public bgd(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
