package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class sye {
    public static WeakReference d;
    public final SharedPreferences a;
    public cc7 b;
    public final ScheduledThreadPoolExecutor c;

    public sye(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized ewe a() {
        ewe eweVar;
        String N = this.b.N();
        Pattern pattern = ewe.d;
        eweVar = null;
        if (!TextUtils.isEmpty(N)) {
            String[] split = N.split("!", -1);
            if (split.length == 2) {
                eweVar = new ewe(split[0], split[1]);
            }
        }
        return eweVar;
    }

    public final synchronized void b() {
        this.b = cc7.w(this.a, this.c);
    }

    public final synchronized void c(ewe eweVar) {
        this.b.R(eweVar.c);
    }
}
