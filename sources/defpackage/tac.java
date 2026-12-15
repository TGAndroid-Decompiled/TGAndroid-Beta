package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class tac {
    public static WeakReference d;
    public final SharedPreferences a;
    public bn9 b;
    public final ScheduledThreadPoolExecutor c;

    public tac(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized h8c a() {
        h8c h8cVar;
        String w = this.b.w();
        Pattern pattern = h8c.d;
        h8cVar = null;
        if (!TextUtils.isEmpty(w)) {
            String[] split = w.split("!", -1);
            if (split.length == 2) {
                h8cVar = new h8c(split[0], split[1]);
            }
        }
        return h8cVar;
    }

    public final synchronized void b() {
        this.b = bn9.l(this.a, this.c);
    }

    public final synchronized void c(h8c h8cVar) {
        this.b.A(h8cVar.c);
    }
}
