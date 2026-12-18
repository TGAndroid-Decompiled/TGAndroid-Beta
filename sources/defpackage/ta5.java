package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class ta5 {
    public final Context a;
    public final String b;
    public final vz c;
    public final bp d;
    public final yo e;
    public final ip f;
    public final Looper g;
    public final int h;
    public final esd i;
    public final vjb j;
    public final za5 k;

    public ta5(Context context, bp bpVar, yo yoVar, sa5 sa5Var) {
        String str;
        mif.i(context, "Null context is not permitted.");
        mif.i(bpVar, "Api must not be null.");
        mif.i(sa5Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        mif.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.b = str;
        this.c = i >= 31 ? new vz(context.getAttributionSource()) : null;
        this.d = bpVar;
        this.e = yoVar;
        this.g = sa5Var.b;
        this.f = new ip(bpVar, yoVar, str);
        this.i = new esd(this);
        za5 e = za5.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = sa5Var.a;
        yo9 yo9Var = e.y;
        yo9Var.sendMessage(yo9Var.obtainMessage(7, this));
    }

    public final p97 a() {
        p97 p97Var = new p97((byte) 27);
        Set set = Collections.EMPTY_SET;
        tt ttVar = (tt) p97Var.b;
        if (ttVar == null) {
            ttVar = new tt(0);
            p97Var.b = ttVar;
        }
        ttVar.addAll(set);
        Context context = this.a;
        p97Var.d = context.getClass().getName();
        p97Var.c = context.getPackageName();
        return p97Var;
    }

    public final Task b(bb4 bb4Var) {
        mif.i(((osd) bb4Var.b).a.b, "Listener has already been released.");
        hsa hsaVar = (hsa) bb4Var.c;
        mif.i((vj6) hsaVar.b, "Listener has already been released.");
        osd osdVar = (osd) bb4Var.b;
        za5 za5Var = this.k;
        za5Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        za5Var.c(taskCompletionSource, osdVar.d, this);
        msd msdVar = new msd(new zsd(new nsd(osdVar, hsaVar), taskCompletionSource), za5Var.r.get(), this);
        yo9 yo9Var = za5Var.y;
        yo9Var.sendMessage(yo9Var.obtainMessage(8, msdVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(vj6 vj6Var, int i) {
        mif.i(vj6Var, "Listener key cannot be null.");
        za5 za5Var = this.k;
        za5Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        za5Var.c(taskCompletionSource, i, this);
        msd msdVar = new msd(new zsd(vj6Var, taskCompletionSource), za5Var.r.get(), this);
        yo9 yo9Var = za5Var.y;
        yo9Var.sendMessage(yo9Var.obtainMessage(13, msdVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, fi0 fi0Var) {
        fi0Var.l();
        za5 za5Var = this.k;
        za5Var.getClass();
        msd msdVar = new msd(new vsd(i, fi0Var), za5Var.r.get(), this);
        yo9 yo9Var = za5Var.y;
        yo9Var.sendMessage(yo9Var.obtainMessage(4, msdVar));
    }

    public final Task e(int i, f2c f2cVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        za5 za5Var = this.k;
        za5Var.getClass();
        za5Var.c(taskCompletionSource, f2cVar.c, this);
        msd msdVar = new msd(new ctd(i, f2cVar, taskCompletionSource, this.j), za5Var.r.get(), this);
        yo9 yo9Var = za5Var.y;
        yo9Var.sendMessage(yo9Var.obtainMessage(4, msdVar));
        return taskCompletionSource.getTask();
    }

    public ta5(Context context, bp bpVar, yo yoVar, vjb vjbVar) {
        this(context, bpVar, yoVar, new sa5(vjbVar, Looper.getMainLooper()));
    }
}
