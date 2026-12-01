package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class o5c {
    public static WeakReference d;
    public final SharedPreferences a;
    public ds9 b;
    public final ScheduledThreadPoolExecutor c;

    public o5c(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized a3c a() {
        a3c a3cVar;
        String t = this.b.t();
        Pattern pattern = a3c.d;
        a3cVar = null;
        if (!TextUtils.isEmpty(t)) {
            String[] split = t.split("!", -1);
            if (split.length == 2) {
                a3cVar = new a3c(split[0], split[1]);
            }
        }
        return a3cVar;
    }

    public final synchronized void b() {
        this.b = ds9.i(this.a, this.c);
    }

    public final synchronized void c(a3c a3cVar) {
        this.b.z(a3cVar.c);
    }
}
