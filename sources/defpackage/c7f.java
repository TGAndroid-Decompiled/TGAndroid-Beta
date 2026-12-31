package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class c7f {
    public static WeakReference d;
    public final SharedPreferences a;
    public c27 b;
    public final ScheduledThreadPoolExecutor c;

    public c7f(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized a5f a() {
        a5f a5fVar;
        String K = this.b.K();
        Pattern pattern = a5f.d;
        a5fVar = null;
        if (!TextUtils.isEmpty(K)) {
            String[] split = K.split("!", -1);
            if (split.length == 2) {
                a5fVar = new a5f(split[0], split[1]);
            }
        }
        return a5fVar;
    }

    public final synchronized void b() {
        this.b = c27.z(this.a, this.c);
    }

    public final synchronized void c(a5f a5fVar) {
        this.b.O(a5fVar.c);
    }
}
