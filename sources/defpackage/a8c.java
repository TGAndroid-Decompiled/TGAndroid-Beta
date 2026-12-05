package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class a8c {
    public static WeakReference d;
    public final SharedPreferences a;
    public du9 b;
    public final ScheduledThreadPoolExecutor c;

    public a8c(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized m5c a() {
        m5c m5cVar;
        String v = this.b.v();
        Pattern pattern = m5c.d;
        m5cVar = null;
        if (!TextUtils.isEmpty(v)) {
            String[] split = v.split("!", -1);
            if (split.length == 2) {
                m5cVar = new m5c(split[0], split[1]);
            }
        }
        return m5cVar;
    }

    public final synchronized void b() {
        this.b = du9.i(this.a, this.c);
    }

    public final synchronized void c(m5c m5cVar) {
        this.b.z(m5cVar.c);
    }
}
