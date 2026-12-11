package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class k55 {
    public final Context a;
    public final String b;
    public final pz c;
    public final zo d;
    public final wo e;
    public final gp f;
    public final Looper g;
    public final int h;
    public final mfd i;
    public final rrf j;
    public final q55 k;

    public k55(Context context, zo zoVar, wo woVar, j55 j55Var) {
        String str;
        f5f.i(context, "Null context is not permitted.");
        f5f.i(zoVar, "Api must not be null.");
        f5f.i(j55Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        f5f.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.b = str;
        this.c = i >= 31 ? new pz(context.getAttributionSource()) : null;
        this.d = zoVar;
        this.e = woVar;
        this.g = j55Var.b;
        this.f = new gp(zoVar, woVar, str);
        this.i = new mfd(this);
        q55 e = q55.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = j55Var.a;
        vg9 vg9Var = e.y;
        vg9Var.sendMessage(vg9Var.obtainMessage(7, this));
    }

    public final x27 a() {
        x27 x27Var = new x27((byte) 24);
        Set set = Collections.EMPTY_SET;
        qt qtVar = (qt) x27Var.b;
        if (qtVar == null) {
            qtVar = new qt(0);
            x27Var.b = qtVar;
        }
        qtVar.addAll(set);
        Context context = this.a;
        x27Var.d = context.getClass().getName();
        x27Var.c = context.getPackageName();
        return x27Var;
    }

    public final Task b(bq4 bq4Var) {
        f5f.i(((wfd) bq4Var.b).a.b, "Listener has already been released.");
        sxa sxaVar = (sxa) bq4Var.c;
        f5f.i((qd6) sxaVar.b, "Listener has already been released.");
        wfd wfdVar = (wfd) bq4Var.b;
        q55 q55Var = this.k;
        q55Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        q55Var.c(taskCompletionSource, wfdVar.d, this);
        ufd ufdVar = new ufd(new hgd(new vfd(wfdVar, sxaVar), taskCompletionSource), q55Var.r.get(), this);
        vg9 vg9Var = q55Var.y;
        vg9Var.sendMessage(vg9Var.obtainMessage(8, ufdVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(qd6 qd6Var, int i) {
        f5f.i(qd6Var, "Listener key cannot be null.");
        q55 q55Var = this.k;
        q55Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        q55Var.c(taskCompletionSource, i, this);
        ufd ufdVar = new ufd(new hgd(qd6Var, taskCompletionSource), q55Var.r.get(), this);
        vg9 vg9Var = q55Var.y;
        vg9Var.sendMessage(vg9Var.obtainMessage(13, ufdVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, th0 th0Var) {
        th0Var.l();
        q55 q55Var = this.k;
        q55Var.getClass();
        ufd ufdVar = new ufd(new dgd(i, th0Var), q55Var.r.get(), this);
        vg9 vg9Var = q55Var.y;
        vg9Var.sendMessage(vg9Var.obtainMessage(4, ufdVar));
    }

    public final Task e(int i, fsb fsbVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        q55 q55Var = this.k;
        q55Var.getClass();
        q55Var.c(taskCompletionSource, fsbVar.c, this);
        ufd ufdVar = new ufd(new kgd(i, fsbVar, taskCompletionSource, this.j), q55Var.r.get(), this);
        vg9 vg9Var = q55Var.y;
        vg9Var.sendMessage(vg9Var.obtainMessage(4, ufdVar));
        return taskCompletionSource.getTask();
    }

    public k55(Context context, zo zoVar, wo woVar, rrf rrfVar) {
        this(context, zoVar, woVar, new j55(rrfVar, Looper.getMainLooper()));
    }
}
