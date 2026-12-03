package defpackage;

import android.os.Handler;
import android.os.Looper;
public final class agd extends Handler {
    public agd(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
