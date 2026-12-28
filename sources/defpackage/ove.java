package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class ove {
    public static WeakReference d;
    public final SharedPreferences a;
    public wa7 b;
    public final ScheduledThreadPoolExecutor c;

    public ove(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized bte a() {
        bte bteVar;
        String N = this.b.N();
        Pattern pattern = bte.d;
        bteVar = null;
        if (!TextUtils.isEmpty(N)) {
            String[] split = N.split("!", -1);
            if (split.length == 2) {
                bteVar = new bte(split[0], split[1]);
            }
        }
        return bteVar;
    }

    public final synchronized void b() {
        this.b = wa7.w(this.a, this.c);
    }

    public final synchronized void c(bte bteVar) {
        this.b.R(bteVar.c);
    }
}
