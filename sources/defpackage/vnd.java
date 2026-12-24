package defpackage;

import android.os.Handler;
import android.os.Looper;
public final class vnd extends Handler {
    public vnd(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
