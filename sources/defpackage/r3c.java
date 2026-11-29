package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class r3c {
    public final Context a;
    public final xh7 b;
    public final gq9 c;
    public final ScheduledThreadPoolExecutor e;
    public final p3c g;
    public final qt d = new poa(0);
    public boolean f = false;

    public r3c(xh7 xh7Var, p3c p3cVar, gq9 gq9Var, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.b = xh7Var;
        this.g = p3cVar;
        this.c = gq9Var;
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

    public final void b(a1c a1cVar) {
        synchronized (this.d) {
            String str = a1cVar.c;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r3c.d():boolean");
    }

    public final void e(long j) {
        this.e.schedule(new t3c(this, this.a, this.b, Math.min(Math.max(30L, j << 1), 28800L)), j, TimeUnit.SECONDS);
        c(true);
    }
}
