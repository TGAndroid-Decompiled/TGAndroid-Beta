package defpackage;

import android.os.Handler;
import android.os.Looper;
public final class gcd extends Handler {
    public gcd(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
