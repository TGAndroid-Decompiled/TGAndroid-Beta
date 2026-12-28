package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class t75 {
    public final Context a;
    public final String b;
    public final g00 c;
    public final mp d;
    public final jp e;
    public final tp f;
    public final Looper g;
    public final int h;
    public final h4g i;
    public final kl2 j;
    public final z75 k;

    public t75(Context context, mp mpVar, jp jpVar, s75 s75Var) {
        String str;
        dvh.i(context, "Null context is not permitted.");
        dvh.i(mpVar, "Api must not be null.");
        dvh.i(s75Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        dvh.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.b = str;
        this.c = i >= 31 ? new g00(context.getAttributionSource()) : null;
        this.d = mpVar;
        this.e = jpVar;
        this.g = s75Var.b;
        this.f = new tp(mpVar, jpVar, str);
        this.i = new h4g(this);
        z75 e = z75.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = s75Var.a;
        gh9 gh9Var = e.y;
        gh9Var.sendMessage(gh9Var.obtainMessage(7, this));
    }

    public final bl2 a() {
        bl2 bl2Var = new bl2((byte) 0, false);
        Set set = Collections.EMPTY_SET;
        du duVar = (du) bl2Var.b;
        if (duVar == null) {
            duVar = new du(0);
            bl2Var.b = duVar;
        }
        duVar.addAll(set);
        Context context = this.a;
        bl2Var.d = context.getClass().getName();
        bl2Var.c = context.getPackageName();
        return bl2Var;
    }

    public final Task b(dy3 dy3Var) {
        dvh.i(((r4g) dy3Var.b).a.b, "Listener has already been released.");
        ck9 ck9Var = (ck9) dy3Var.c;
        dvh.i((te6) ck9Var.b, "Listener has already been released.");
        r4g r4gVar = (r4g) dy3Var.b;
        z75 z75Var = this.k;
        z75Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        z75Var.c(taskCompletionSource, r4gVar.d, this);
        p4g p4gVar = new p4g(new c5g(new q4g(r4gVar, ck9Var), taskCompletionSource), z75Var.r.get(), this);
        gh9 gh9Var = z75Var.y;
        gh9Var.sendMessage(gh9Var.obtainMessage(8, p4gVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(te6 te6Var, int i) {
        dvh.i(te6Var, "Listener key cannot be null.");
        z75 z75Var = this.k;
        z75Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        z75Var.c(taskCompletionSource, i, this);
        p4g p4gVar = new p4g(new c5g(te6Var, taskCompletionSource), z75Var.r.get(), this);
        gh9 gh9Var = z75Var.y;
        gh9Var.sendMessage(gh9Var.obtainMessage(13, p4gVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, ji0 ji0Var) {
        ji0Var.l();
        z75 z75Var = this.k;
        z75Var.getClass();
        p4g p4gVar = new p4g(new y4g(i, ji0Var), z75Var.r.get(), this);
        gh9 gh9Var = z75Var.y;
        gh9Var.sendMessage(gh9Var.obtainMessage(4, p4gVar));
    }

    public final Task e(int i, yee yeeVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        z75 z75Var = this.k;
        z75Var.getClass();
        z75Var.c(taskCompletionSource, yeeVar.c, this);
        p4g p4gVar = new p4g(new f5g(i, yeeVar, taskCompletionSource, this.j), z75Var.r.get(), this);
        gh9 gh9Var = z75Var.y;
        gh9Var.sendMessage(gh9Var.obtainMessage(4, p4gVar));
        return taskCompletionSource.getTask();
    }

    public t75(Context context, mp mpVar, jp jpVar, kl2 kl2Var) {
        this(context, mpVar, jpVar, new s75(kl2Var, Looper.getMainLooper()));
    }
}
