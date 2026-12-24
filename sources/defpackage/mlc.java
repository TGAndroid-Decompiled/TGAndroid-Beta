package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class mlc {
    public final Context a;
    public final pt7 b;
    public final xh8 c;
    public final ScheduledThreadPoolExecutor e;
    public final klc g;
    public final ru d = new f5b(0);
    public boolean f = false;

    public mlc(pt7 pt7Var, klc klcVar, xh8 xh8Var, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.b = pt7Var;
        this.g = klcVar;
        this.c = xh8Var;
        this.a = context;
        this.e = scheduledThreadPoolExecutor;
    }

    public static boolean a() {
        if (!Log.isLoggable("FirebaseMessaging", 3)) {
            if (Build.VERSION.SDK_INT != 23 || !Log.isLoggable("FirebaseMessaging", 3)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void b(yic yicVar) {
        synchronized (this.d) {
            String str = yicVar.c;
            if (!this.d.containsKey(str)) {
                return;
            }
            ArrayDeque arrayDeque = (ArrayDeque) this.d.get(str);
            TaskCompletionSource taskCompletionSource = (TaskCompletionSource) arrayDeque.poll();
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(null);
            }
            if (arrayDeque.isEmpty()) {
                this.d.remove(str);
            }
        }
    }

    public final synchronized void c(boolean z) {
        this.f = z;
    }

    public final boolean d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mlc.d():boolean");
    }

    public final void e(long j) {
        this.e.schedule(new olc(this, this.a, this.b, Math.min(Math.max(30L, j << 1), 28800L)), j, TimeUnit.SECONDS);
        c(true);
    }
}
