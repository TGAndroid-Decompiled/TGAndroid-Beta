package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class ckc {
    public final Context a;
    public final bt7 b;
    public final xg8 c;
    public final ScheduledThreadPoolExecutor e;
    public final akc g;
    public final ru d = new f4b(0);
    public boolean f = false;

    public ckc(bt7 bt7Var, akc akcVar, xg8 xg8Var, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.b = bt7Var;
        this.g = akcVar;
        this.c = xg8Var;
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

    public final void b(ohc ohcVar) {
        synchronized (this.d) {
            String str = ohcVar.c;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ckc.d():boolean");
    }

    public final void e(long j) {
        this.e.schedule(new ekc(this, this.a, this.b, Math.min(Math.max(30L, j << 1), 28800L)), j, TimeUnit.SECONDS);
        c(true);
    }
}
