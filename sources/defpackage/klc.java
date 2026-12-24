package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class klc {
    public static WeakReference d;
    public final SharedPreferences a;
    public xh8 b;
    public final ScheduledThreadPoolExecutor c;

    public klc(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized yic a() {
        yic yicVar;
        String U = this.b.U();
        Pattern pattern = yic.d;
        yicVar = null;
        if (!TextUtils.isEmpty(U)) {
            String[] split = U.split("!", -1);
            if (split.length == 2) {
                yicVar = new yic(split[0], split[1]);
            }
        }
        return yicVar;
    }

    public final synchronized void b() {
        this.b = xh8.C(this.a, this.c);
    }

    public final synchronized void c(yic yicVar) {
        this.b.Y(yicVar.c);
    }
}
