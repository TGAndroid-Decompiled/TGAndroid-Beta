package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class bc5 {
    public final Context a;
    public final String b;
    public final x00 c;
    public final bq d;
    public final yp e;
    public final iq f;
    public final Looper g;
    public final int h;
    public final rud i;
    public final tlb j;
    public final hc5 k;

    public bc5(Context context, bq bqVar, yp ypVar, ac5 ac5Var) {
        String str;
        zkf.i(context, "Null context is not permitted.");
        zkf.i(bqVar, "Api must not be null.");
        zkf.i(ac5Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        zkf.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.b = str;
        this.c = i >= 31 ? new x00(context.getAttributionSource()) : null;
        this.d = bqVar;
        this.e = ypVar;
        this.g = ac5Var.b;
        this.f = new iq(bqVar, ypVar, str);
        this.i = new rud(this);
        hc5 e = hc5.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = ac5Var.a;
        rq9 rq9Var = e.y;
        rq9Var.sendMessage(rq9Var.obtainMessage(7, this));
    }

    public final bb7 a() {
        bb7 bb7Var = new bb7((byte) 28);
        Set set = Collections.EMPTY_SET;
        tu tuVar = (tu) bb7Var.b;
        if (tuVar == null) {
            tuVar = new tu(0);
            bb7Var.b = tuVar;
        }
        tuVar.addAll(set);
        Context context = this.a;
        bb7Var.d = context.getClass().getName();
        bb7Var.c = context.getPackageName();
        return bb7Var;
    }

    public final Task b(ct4 ct4Var) {
        zkf.i(((bvd) ct4Var.b).a.b, "Listener has already been released.");
        e6b e6bVar = (e6b) ct4Var.c;
        zkf.i((el6) e6bVar.b, "Listener has already been released.");
        bvd bvdVar = (bvd) ct4Var.b;
        hc5 hc5Var = this.k;
        hc5Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        hc5Var.c(taskCompletionSource, bvdVar.d, this);
        zud zudVar = new zud(new mvd(new avd(bvdVar, e6bVar), taskCompletionSource), hc5Var.r.get(), this);
        rq9 rq9Var = hc5Var.y;
        rq9Var.sendMessage(rq9Var.obtainMessage(8, zudVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(el6 el6Var, int i) {
        zkf.i(el6Var, "Listener key cannot be null.");
        hc5 hc5Var = this.k;
        hc5Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        hc5Var.c(taskCompletionSource, i, this);
        zud zudVar = new zud(new mvd(el6Var, taskCompletionSource), hc5Var.r.get(), this);
        rq9 rq9Var = hc5Var.y;
        rq9Var.sendMessage(rq9Var.obtainMessage(13, zudVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, fj0 fj0Var) {
        fj0Var.l();
        hc5 hc5Var = this.k;
        hc5Var.getClass();
        zud zudVar = new zud(new ivd(i, fj0Var), hc5Var.r.get(), this);
        rq9 rq9Var = hc5Var.y;
        rq9Var.sendMessage(rq9Var.obtainMessage(4, zudVar));
    }

    public final Task e(int i, g4c g4cVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        hc5 hc5Var = this.k;
        hc5Var.getClass();
        hc5Var.c(taskCompletionSource, g4cVar.c, this);
        zud zudVar = new zud(new pvd(i, g4cVar, taskCompletionSource, this.j), hc5Var.r.get(), this);
        rq9 rq9Var = hc5Var.y;
        rq9Var.sendMessage(rq9Var.obtainMessage(4, zudVar));
        return taskCompletionSource.getTask();
    }

    public bc5(Context context, bq bqVar, yp ypVar, tlb tlbVar) {
        this(context, bqVar, ypVar, new ac5(tlbVar, Looper.getMainLooper()));
    }
}
