package defpackage;

import android.os.Handler;
import android.os.Looper;
public final class oid extends Handler {
    public oid(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
