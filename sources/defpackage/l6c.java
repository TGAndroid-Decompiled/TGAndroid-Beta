package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class l6c {
    public static WeakReference d;
    public final SharedPreferences a;
    public xs9 b;
    public final ScheduledThreadPoolExecutor c;

    public l6c(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized x3c a() {
        x3c x3cVar;
        String w = this.b.w();
        Pattern pattern = x3c.d;
        x3cVar = null;
        if (!TextUtils.isEmpty(w)) {
            String[] split = w.split("!", -1);
            if (split.length == 2) {
                x3cVar = new x3c(split[0], split[1]);
            }
        }
        return x3cVar;
    }

    public final synchronized void b() {
        this.b = xs9.l(this.a, this.c);
    }

    public final synchronized void c(x3c x3cVar) {
        this.b.z(x3cVar.c);
    }
}
