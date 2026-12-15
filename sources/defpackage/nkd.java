package defpackage;

import android.os.Handler;
import android.os.Looper;
public final class nkd extends Handler {
    public nkd(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
