package defpackage;

import android.os.Handler;
import android.os.Looper;
public final class phd extends Handler {
    public phd(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
