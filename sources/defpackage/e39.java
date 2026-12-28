package defpackage;

import android.os.Handler;
import android.os.Looper;
public abstract class e39 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
