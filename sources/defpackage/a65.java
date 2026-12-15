package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class a65 {
    public final Context a;
    public final String b;
    public final qz c;
    public final ap d;
    public final xo e;
    public final hp f;
    public final Looper g;
    public final int h;
    public final ehd i;
    public final ktf j;
    public final g65 k;

    public a65(Context context, ap apVar, xo xoVar, z55 z55Var) {
        String str;
        z6f.i(context, "Null context is not permitted.");
        z6f.i(apVar, "Api must not be null.");
        z6f.i(z55Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        z6f.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.b = str;
        this.c = i >= 31 ? new qz(context.getAttributionSource()) : null;
        this.d = apVar;
        this.e = xoVar;
        this.g = z55Var.b;
        this.f = new hp(apVar, xoVar, str);
        this.i = new ehd(this);
        g65 e = g65.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = z55Var.a;
        xh9 xh9Var = e.y;
        xh9Var.sendMessage(xh9Var.obtainMessage(7, this));
    }

    public final s37 a() {
        s37 s37Var = new s37((byte) 24);
        Set set = Collections.EMPTY_SET;
        rt rtVar = (rt) s37Var.b;
        if (rtVar == null) {
            rtVar = new rt(0);
            s37Var.b = rtVar;
        }
        rtVar.addAll(set);
        Context context = this.a;
        s37Var.d = context.getClass().getName();
        s37Var.c = context.getPackageName();
        return s37Var;
    }

    public final Task b(oq4 oq4Var) {
        z6f.i(((ohd) oq4Var.b).a.b, "Listener has already been released.");
        jgc jgcVar = (jgc) oq4Var.c;
        z6f.i((me6) jgcVar.b, "Listener has already been released.");
        ohd ohdVar = (ohd) oq4Var.b;
        g65 g65Var = this.k;
        g65Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        g65Var.c(taskCompletionSource, ohdVar.d, this);
        mhd mhdVar = new mhd(new zhd(new nhd(ohdVar, jgcVar), taskCompletionSource), g65Var.r.get(), this);
        xh9 xh9Var = g65Var.y;
        xh9Var.sendMessage(xh9Var.obtainMessage(8, mhdVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(me6 me6Var, int i) {
        z6f.i(me6Var, "Listener key cannot be null.");
        g65 g65Var = this.k;
        g65Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        g65Var.c(taskCompletionSource, i, this);
        mhd mhdVar = new mhd(new zhd(me6Var, taskCompletionSource), g65Var.r.get(), this);
        xh9 xh9Var = g65Var.y;
        xh9Var.sendMessage(xh9Var.obtainMessage(13, mhdVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, th0 th0Var) {
        th0Var.l();
        g65 g65Var = this.k;
        g65Var.getClass();
        mhd mhdVar = new mhd(new vhd(i, th0Var), g65Var.r.get(), this);
        xh9 xh9Var = g65Var.y;
        xh9Var.sendMessage(xh9Var.obtainMessage(4, mhdVar));
    }

    public final Task e(int i, rtb rtbVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        g65 g65Var = this.k;
        g65Var.getClass();
        g65Var.c(taskCompletionSource, rtbVar.c, this);
        mhd mhdVar = new mhd(new cid(i, rtbVar, taskCompletionSource, this.j), g65Var.r.get(), this);
        xh9 xh9Var = g65Var.y;
        xh9Var.sendMessage(xh9Var.obtainMessage(4, mhdVar));
        return taskCompletionSource.getTask();
    }

    public a65(Context context, ap apVar, xo xoVar, ktf ktfVar) {
        this(context, apVar, xoVar, new z55(ktfVar, Looper.getMainLooper()));
    }
}
