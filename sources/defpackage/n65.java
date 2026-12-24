package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class n65 {
    public final Context a;
    public final String b;
    public final qz c;
    public final ap d;
    public final xo e;
    public final hp f;
    public final Looper g;
    public final int h;
    public final bld i;
    public final gxf j;
    public final t65 k;

    public n65(Context context, ap apVar, xo xoVar, m65 m65Var) {
        String str;
        saf.i(context, "Null context is not permitted.");
        saf.i(apVar, "Api must not be null.");
        saf.i(m65Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        saf.i(applicationContext, "The provided context did not have an application context.");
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
        this.g = m65Var.b;
        this.f = new hp(apVar, xoVar, str);
        this.i = new bld(this);
        t65 e = t65.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = m65Var.a;
        yj9 yj9Var = e.y;
        yj9Var.sendMessage(yj9Var.obtainMessage(7, this));
    }

    public final b57 a() {
        b57 b57Var = new b57((byte) 25);
        Set set = Collections.EMPTY_SET;
        rt rtVar = (rt) b57Var.b;
        if (rtVar == null) {
            rtVar = new rt(0);
            b57Var.b = rtVar;
        }
        rtVar.addAll(set);
        Context context = this.a;
        b57Var.d = context.getClass().getName();
        b57Var.c = context.getPackageName();
        return b57Var;
    }

    public final Task b(xq4 xq4Var) {
        saf.i(((lld) xq4Var.b).a.b, "Listener has already been released.");
        awb awbVar = (awb) xq4Var.c;
        saf.i((df6) awbVar.b, "Listener has already been released.");
        lld lldVar = (lld) xq4Var.b;
        t65 t65Var = this.k;
        t65Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        t65Var.c(taskCompletionSource, lldVar.d, this);
        jld jldVar = new jld(new wld(new kld(lldVar, awbVar), taskCompletionSource), t65Var.r.get(), this);
        yj9 yj9Var = t65Var.y;
        yj9Var.sendMessage(yj9Var.obtainMessage(8, jldVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(df6 df6Var, int i) {
        saf.i(df6Var, "Listener key cannot be null.");
        t65 t65Var = this.k;
        t65Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        t65Var.c(taskCompletionSource, i, this);
        jld jldVar = new jld(new wld(df6Var, taskCompletionSource), t65Var.r.get(), this);
        yj9 yj9Var = t65Var.y;
        yj9Var.sendMessage(yj9Var.obtainMessage(13, jldVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, th0 th0Var) {
        th0Var.l();
        t65 t65Var = this.k;
        t65Var.getClass();
        jld jldVar = new jld(new sld(i, th0Var), t65Var.r.get(), this);
        yj9 yj9Var = t65Var.y;
        yj9Var.sendMessage(yj9Var.obtainMessage(4, jldVar));
    }

    public final Task e(int i, lwb lwbVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        t65 t65Var = this.k;
        t65Var.getClass();
        t65Var.c(taskCompletionSource, lwbVar.c, this);
        jld jldVar = new jld(new zld(i, lwbVar, taskCompletionSource, this.j), t65Var.r.get(), this);
        yj9 yj9Var = t65Var.y;
        yj9Var.sendMessage(yj9Var.obtainMessage(4, jldVar));
        return taskCompletionSource.getTask();
    }

    public n65(Context context, ap apVar, xo xoVar, gxf gxfVar) {
        this(context, apVar, xoVar, new m65(gxfVar, Looper.getMainLooper()));
    }
}
