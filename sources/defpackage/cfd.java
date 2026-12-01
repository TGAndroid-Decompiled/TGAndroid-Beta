package defpackage;

import android.os.Handler;
import android.os.Looper;
public final class cfd extends Handler {
    public cfd(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
