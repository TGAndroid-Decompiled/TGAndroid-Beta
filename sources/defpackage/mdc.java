package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class mdc {
    public static WeakReference d;
    public final SharedPreferences a;
    public on9 b;
    public final ScheduledThreadPoolExecutor c;

    public mdc(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized abc a() {
        abc abcVar;
        String H = this.b.H();
        Pattern pattern = abc.d;
        abcVar = null;
        if (!TextUtils.isEmpty(H)) {
            String[] split = H.split("!", -1);
            if (split.length == 2) {
                abcVar = new abc(split[0], split[1]);
            }
        }
        return abcVar;
    }

    public final synchronized void b() {
        this.b = on9.q(this.a, this.c);
    }

    public final synchronized void c(abc abcVar) {
        this.b.N(abcVar.c);
    }
}
