package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class r5c {
    public static WeakReference d;
    public final SharedPreferences a;
    public gs9 b;
    public final ScheduledThreadPoolExecutor c;

    public r5c(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized d3c a() {
        d3c d3cVar;
        String t = this.b.t();
        Pattern pattern = d3c.d;
        d3cVar = null;
        if (!TextUtils.isEmpty(t)) {
            String[] split = t.split("!", -1);
            if (split.length == 2) {
                d3cVar = new d3c(split[0], split[1]);
            }
        }
        return d3cVar;
    }

    public final synchronized void b() {
        this.b = gs9.i(this.a, this.c);
    }

    public final synchronized void c(d3c d3cVar) {
        this.b.z(d3cVar.c);
    }
}
