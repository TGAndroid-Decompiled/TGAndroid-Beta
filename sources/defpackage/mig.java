package defpackage;

import android.os.Handler;
import android.os.Looper;
public final class mig extends Handler {
    public mig(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
