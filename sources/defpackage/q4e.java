package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class q4e {
    public final Context a;
    public final lt7 b;
    public final sh8 c;
    public final ScheduledThreadPoolExecutor e;
    public final o4e g;
    public final pu d = new x4b(0);
    public boolean f = false;

    public q4e(lt7 lt7Var, o4e o4eVar, sh8 sh8Var, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.b = lt7Var;
        this.g = o4eVar;
        this.c = sh8Var;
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

    public final void b(c2e c2eVar) {
        synchronized (this.d) {
            String str = c2eVar.c;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q4e.d():boolean");
    }

    public final void e(long j) {
        this.e.schedule(new s4e(this, this.a, this.b, Math.min(Math.max(30L, j << 1), 28800L)), j, TimeUnit.SECONDS);
        c(true);
    }
}
