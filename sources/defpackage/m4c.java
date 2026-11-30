package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class m4c {
    public static WeakReference d;
    public final SharedPreferences a;
    public er9 b;
    public final ScheduledThreadPoolExecutor c;

    public m4c(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized w1c a() {
        w1c w1cVar;
        String w = this.b.w();
        Pattern pattern = w1c.d;
        w1cVar = null;
        if (!TextUtils.isEmpty(w)) {
            String[] split = w.split("!", -1);
            if (split.length == 2) {
                w1cVar = new w1c(split[0], split[1]);
            }
        }
        return w1cVar;
    }

    public final synchronized void b() {
        this.b = er9.l(this.a, this.c);
    }

    public final synchronized void c(w1c w1cVar) {
        this.b.z(w1cVar.c);
    }
}
