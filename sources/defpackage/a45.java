package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class a45 {
    public final Context a;
    public final String b;
    public final gz c;
    public final no d;
    public final ko e;
    public final uo f;
    public final Looper g;
    public final int h;
    public final ued i;
    public final arf j;
    public final g45 k;

    public a45(Context context, no noVar, ko koVar, z35 z35Var) {
        String str;
        n4f.i(context, "Null context is not permitted.");
        n4f.i(noVar, "Api must not be null.");
        n4f.i(z35Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        n4f.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.b = str;
        this.c = i >= 31 ? new gz(context.getAttributionSource()) : null;
        this.d = noVar;
        this.e = koVar;
        this.g = z35Var.b;
        this.f = new uo(noVar, koVar, str);
        this.i = new ued(this);
        g45 e = g45.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = z35Var.a;
        qf9 qf9Var = e.y;
        qf9Var.sendMessage(qf9Var.obtainMessage(7, this));
    }

    public final z17 a() {
        z17 z17Var = new z17((byte) 24);
        Set set = Collections.EMPTY_SET;
        et etVar = (et) z17Var.b;
        if (etVar == null) {
            etVar = new et(0);
            z17Var.b = etVar;
        }
        etVar.addAll(set);
        Context context = this.a;
        z17Var.d = context.getClass().getName();
        z17Var.c = context.getPackageName();
        return z17Var;
    }

    public final Task b(cq4 cq4Var) {
        n4f.i(((efd) cq4Var.b).a.b, "Listener has already been released.");
        wqb wqbVar = (wqb) cq4Var.c;
        n4f.i((hc6) wqbVar.b, "Listener has already been released.");
        efd efdVar = (efd) cq4Var.b;
        g45 g45Var = this.k;
        g45Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        g45Var.c(taskCompletionSource, efdVar.d, this);
        cfd cfdVar = new cfd(new pfd(new dfd(efdVar, wqbVar), taskCompletionSource), g45Var.r.get(), this);
        qf9 qf9Var = g45Var.y;
        qf9Var.sendMessage(qf9Var.obtainMessage(8, cfdVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(hc6 hc6Var, int i) {
        n4f.i(hc6Var, "Listener key cannot be null.");
        g45 g45Var = this.k;
        g45Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        g45Var.c(taskCompletionSource, i, this);
        cfd cfdVar = new cfd(new pfd(hc6Var, taskCompletionSource), g45Var.r.get(), this);
        qf9 qf9Var = g45Var.y;
        qf9Var.sendMessage(qf9Var.obtainMessage(13, cfdVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, ih0 ih0Var) {
        ih0Var.l();
        g45 g45Var = this.k;
        g45Var.getClass();
        cfd cfdVar = new cfd(new lfd(i, ih0Var), g45Var.r.get(), this);
        qf9 qf9Var = g45Var.y;
        qf9Var.sendMessage(qf9Var.obtainMessage(4, cfdVar));
    }

    public final Task e(int i, hrb hrbVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        g45 g45Var = this.k;
        g45Var.getClass();
        g45Var.c(taskCompletionSource, hrbVar.c, this);
        cfd cfdVar = new cfd(new sfd(i, hrbVar, taskCompletionSource, this.j), g45Var.r.get(), this);
        qf9 qf9Var = g45Var.y;
        qf9Var.sendMessage(qf9Var.obtainMessage(4, cfdVar));
        return taskCompletionSource.getTask();
    }

    public a45(Context context, no noVar, ko koVar, arf arfVar) {
        this(context, noVar, koVar, new z35(arfVar, Looper.getMainLooper()));
    }
}
