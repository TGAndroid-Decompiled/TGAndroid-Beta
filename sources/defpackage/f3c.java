package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class f3c {
    public static WeakReference d;
    public final SharedPreferences a;
    public uq9 b;
    public final ScheduledThreadPoolExecutor c;

    public f3c(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized p0c a() {
        p0c p0cVar;
        String w = this.b.w();
        Pattern pattern = p0c.d;
        p0cVar = null;
        if (!TextUtils.isEmpty(w)) {
            String[] split = w.split("!", -1);
            if (split.length == 2) {
                p0cVar = new p0c(split[0], split[1]);
            }
        }
        return p0cVar;
    }

    public final synchronized void b() {
        this.b = uq9.j(this.a, this.c);
    }

    public final synchronized void c(p0c p0cVar) {
        this.b.z(p0cVar.c);
    }
}
