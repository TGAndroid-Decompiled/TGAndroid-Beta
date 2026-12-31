package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class e7f {
    public final Context a;
    public final hj7 b;
    public final c27 c;
    public final ScheduledThreadPoolExecutor e;
    public final c7f g;
    public final cu d = new zoa(0);
    public boolean f = false;

    public e7f(hj7 hj7Var, c7f c7fVar, c27 c27Var, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.b = hj7Var;
        this.g = c7fVar;
        this.c = c27Var;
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

    public final void b(a5f a5fVar) {
        synchronized (this.d) {
            String str = a5fVar.c;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e7f.d():boolean");
    }

    public final void e(long j) {
        this.e.schedule(new g7f(this, this.a, this.b, Math.min(Math.max(30L, j << 1), 28800L)), j, TimeUnit.SECONDS);
        c(true);
    }
}
