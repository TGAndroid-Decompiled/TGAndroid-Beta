package defpackage;

import android.os.Handler;
import android.os.Looper;
public final class bfd extends Handler {
    public bfd(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
