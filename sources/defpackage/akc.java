package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class akc {
    public static WeakReference d;
    public final SharedPreferences a;
    public xg8 b;
    public final ScheduledThreadPoolExecutor c;

    public akc(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized ohc a() {
        ohc ohcVar;
        String U = this.b.U();
        Pattern pattern = ohc.d;
        ohcVar = null;
        if (!TextUtils.isEmpty(U)) {
            String[] split = U.split("!", -1);
            if (split.length == 2) {
                ohcVar = new ohc(split[0], split[1]);
            }
        }
        return ohcVar;
    }

    public final synchronized void b() {
        this.b = xg8.C(this.a, this.c);
    }

    public final synchronized void c(ohc ohcVar) {
        this.b.Y(ohcVar.c);
    }
}
