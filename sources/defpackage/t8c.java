package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class t8c {
    public static WeakReference d;
    public final SharedPreferences a;
    public op9 b;
    public final ScheduledThreadPoolExecutor c;

    public t8c(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized h6c a() {
        h6c h6cVar;
        String w = this.b.w();
        Pattern pattern = h6c.d;
        h6cVar = null;
        if (!TextUtils.isEmpty(w)) {
            String[] split = w.split("!", -1);
            if (split.length == 2) {
                h6cVar = new h6c(split[0], split[1]);
            }
        }
        return h6cVar;
    }

    public final synchronized void b() {
        this.b = op9.j(this.a, this.c);
    }

    public final synchronized void c(h6c h6cVar) {
        this.b.z(h6cVar.c);
    }
}
