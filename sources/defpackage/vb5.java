package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class vb5 {
    public final Context a;
    public final String b;
    public final v00 c;
    public final zp d;
    public final wp e;
    public final gq f;
    public final Looper g;
    public final int h;
    public final xdf i;
    public final mlb j;
    public final bc5 k;

    public vb5(Context context, zp zpVar, wp wpVar, ub5 ub5Var) {
        String str;
        g4h.i(context, "Null context is not permitted.");
        g4h.i(zpVar, "Api must not be null.");
        g4h.i(ub5Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        g4h.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.b = str;
        this.c = i >= 31 ? new v00(context.getAttributionSource()) : null;
        this.d = zpVar;
        this.e = wpVar;
        this.g = ub5Var.b;
        this.f = new gq(zpVar, wpVar, str);
        this.i = new xdf(this);
        bc5 e = bc5.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = ub5Var.a;
        lq9 lq9Var = e.y;
        lq9Var.sendMessage(lq9Var.obtainMessage(7, this));
    }

    public final ta7 a() {
        ta7 ta7Var = new ta7((byte) 28);
        Set set = Collections.EMPTY_SET;
        ru ruVar = (ru) ta7Var.b;
        if (ruVar == null) {
            ruVar = new ru(0);
            ta7Var.b = ruVar;
        }
        ruVar.addAll(set);
        Context context = this.a;
        ta7Var.d = context.getClass().getName();
        ta7Var.c = context.getPackageName();
        return ta7Var;
    }

    public final Task b(us4 us4Var) {
        g4h.i(((hef) us4Var.b).a.b, "Listener has already been released.");
        x5b x5bVar = (x5b) us4Var.c;
        g4h.i((yk6) x5bVar.b, "Listener has already been released.");
        hef hefVar = (hef) us4Var.b;
        bc5 bc5Var = this.k;
        bc5Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        bc5Var.c(taskCompletionSource, hefVar.d, this);
        fef fefVar = new fef(new sef(new gef(hefVar, x5bVar), taskCompletionSource), bc5Var.r.get(), this);
        lq9 lq9Var = bc5Var.y;
        lq9Var.sendMessage(lq9Var.obtainMessage(8, fefVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(yk6 yk6Var, int i) {
        g4h.i(yk6Var, "Listener key cannot be null.");
        bc5 bc5Var = this.k;
        bc5Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        bc5Var.c(taskCompletionSource, i, this);
        fef fefVar = new fef(new sef(yk6Var, taskCompletionSource), bc5Var.r.get(), this);
        lq9 lq9Var = bc5Var.y;
        lq9Var.sendMessage(lq9Var.obtainMessage(13, fefVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, cj0 cj0Var) {
        cj0Var.l();
        bc5 bc5Var = this.k;
        bc5Var.getClass();
        fef fefVar = new fef(new oef(i, cj0Var), bc5Var.r.get(), this);
        lq9 lq9Var = bc5Var.y;
        lq9Var.sendMessage(lq9Var.obtainMessage(4, fefVar));
    }

    public final Task e(int i, lnd lndVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        bc5 bc5Var = this.k;
        bc5Var.getClass();
        bc5Var.c(taskCompletionSource, lndVar.c, this);
        fef fefVar = new fef(new vef(i, lndVar, taskCompletionSource, this.j), bc5Var.r.get(), this);
        lq9 lq9Var = bc5Var.y;
        lq9Var.sendMessage(lq9Var.obtainMessage(4, fefVar));
        return taskCompletionSource.getTask();
    }

    public vb5(Context context, zp zpVar, wp wpVar, mlb mlbVar) {
        this(context, zpVar, wpVar, new ub5(mlbVar, Looper.getMainLooper()));
    }
}
