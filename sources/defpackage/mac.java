package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class mac {
    public static WeakReference d;
    public final SharedPreferences a;
    public ym9 b;
    public final ScheduledThreadPoolExecutor c;

    public mac(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized a8c a() {
        a8c a8cVar;
        String w = this.b.w();
        Pattern pattern = a8c.d;
        a8cVar = null;
        if (!TextUtils.isEmpty(w)) {
            String[] split = w.split("!", -1);
            if (split.length == 2) {
                a8cVar = new a8c(split[0], split[1]);
            }
        }
        return a8cVar;
    }

    public final synchronized void b() {
        this.b = ym9.l(this.a, this.c);
    }

    public final synchronized void c(a8c a8cVar) {
        this.b.A(a8cVar.c);
    }
}
