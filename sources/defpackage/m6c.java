package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class m6c {
    public static WeakReference d;
    public final SharedPreferences a;
    public ys9 b;
    public final ScheduledThreadPoolExecutor c;

    public m6c(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized y3c a() {
        y3c y3cVar;
        String w = this.b.w();
        Pattern pattern = y3c.d;
        y3cVar = null;
        if (!TextUtils.isEmpty(w)) {
            String[] split = w.split("!", -1);
            if (split.length == 2) {
                y3cVar = new y3c(split[0], split[1]);
            }
        }
        return y3cVar;
    }

    public final synchronized void b() {
        this.b = ys9.l(this.a, this.c);
    }

    public final synchronized void c(y3c y3cVar) {
        this.b.z(y3cVar.c);
    }
}
