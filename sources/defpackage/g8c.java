package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class g8c {
    public static WeakReference d;
    public final SharedPreferences a;
    public ou9 b;
    public final ScheduledThreadPoolExecutor c;

    public g8c(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized t5c a() {
        t5c t5cVar;
        String w = this.b.w();
        Pattern pattern = t5c.d;
        t5cVar = null;
        if (!TextUtils.isEmpty(w)) {
            String[] split = w.split("!", -1);
            if (split.length == 2) {
                t5cVar = new t5c(split[0], split[1]);
            }
        }
        return t5cVar;
    }

    public final synchronized void b() {
        this.b = ou9.m(this.a, this.c);
    }

    public final synchronized void c(t5c t5cVar) {
        this.b.z(t5cVar.c);
    }
}
