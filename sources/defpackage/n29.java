package defpackage;

import android.os.Handler;
import android.os.Looper;
public abstract class n29 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
