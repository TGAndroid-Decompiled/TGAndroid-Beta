package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class ijc {
    public final Context a;
    public final ds7 b;
    public final e29 c;
    public final ScheduledThreadPoolExecutor e;
    public final gjc g;
    public final rt d = new j3b(0);
    public boolean f = false;

    public ijc(ds7 ds7Var, gjc gjcVar, e29 e29Var, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.b = ds7Var;
        this.g = gjcVar;
        this.c = e29Var;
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

    public final void b(sgc sgcVar) {
        synchronized (this.d) {
            String str = sgcVar.c;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ijc.d():boolean");
    }

    public final void e(long j) {
        this.e.schedule(new kjc(this, this.a, this.b, Math.min(Math.max(30L, j << 1), 28800L)), j, TimeUnit.SECONDS);
        c(true);
    }
}
