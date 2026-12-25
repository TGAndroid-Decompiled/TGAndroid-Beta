package defpackage;

import android.os.Handler;
import android.os.Looper;
public final class gwd extends Handler {
    public gwd(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
