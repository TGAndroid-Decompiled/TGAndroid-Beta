package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;
public final class gjc {
    public static WeakReference d;
    public final SharedPreferences a;
    public e29 b;
    public final ScheduledThreadPoolExecutor c;

    public gjc(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized sgc a() {
        sgc sgcVar;
        String U = this.b.U();
        Pattern pattern = sgc.d;
        sgcVar = null;
        if (!TextUtils.isEmpty(U)) {
            String[] split = U.split("!", -1);
            if (split.length == 2) {
                sgcVar = new sgc(split[0], split[1]);
            }
        }
        return sgcVar;
    }

    public final synchronized void b() {
        this.b = e29.C(this.a, this.c);
    }

    public final synchronized void c(sgc sgcVar) {
        this.b.Y(sgcVar.c);
    }
}
