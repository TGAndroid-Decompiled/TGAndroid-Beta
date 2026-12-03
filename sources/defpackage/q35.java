package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class q35 {
    public final Context a;
    public final String b;
    public final fz c;
    public final mo d;
    public final jo e;
    public final to f;
    public final Looper g;
    public final int h;
    public final fdd i;
    public final lpf j;
    public final w35 k;

    public q35(Context context, mo moVar, jo joVar, p35 p35Var) {
        String str;
        u2f.i(context, "Null context is not permitted.");
        u2f.i(moVar, "Api must not be null.");
        u2f.i(p35Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        u2f.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.b = str;
        this.c = i >= 31 ? new fz(context.getAttributionSource()) : null;
        this.d = moVar;
        this.e = joVar;
        this.g = p35Var.b;
        this.f = new to(moVar, joVar, str);
        this.i = new fdd(this);
        w35 e = w35.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = p35Var.a;
        ke9 ke9Var = e.y;
        ke9Var.sendMessage(ke9Var.obtainMessage(7, this));
    }

    public final n17 a() {
        n17 n17Var = new n17((byte) 24);
        Set set = Collections.EMPTY_SET;
        dt dtVar = (dt) n17Var.b;
        if (dtVar == null) {
            dtVar = new dt(0);
            n17Var.b = dtVar;
        }
        dtVar.addAll(set);
        Context context = this.a;
        n17Var.d = context.getClass().getName();
        n17Var.c = context.getPackageName();
        return n17Var;
    }

    public final Task b(sp4 sp4Var) {
        u2f.i(((pdd) sp4Var.b).a.b, "Listener has already been released.");
        ipb ipbVar = (ipb) sp4Var.c;
        u2f.i((vb6) ipbVar.b, "Listener has already been released.");
        pdd pddVar = (pdd) sp4Var.b;
        w35 w35Var = this.k;
        w35Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        w35Var.c(taskCompletionSource, pddVar.d, this);
        ndd nddVar = new ndd(new aed(new odd(pddVar, ipbVar), taskCompletionSource), w35Var.r.get(), this);
        ke9 ke9Var = w35Var.y;
        ke9Var.sendMessage(ke9Var.obtainMessage(8, nddVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(vb6 vb6Var, int i) {
        u2f.i(vb6Var, "Listener key cannot be null.");
        w35 w35Var = this.k;
        w35Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        w35Var.c(taskCompletionSource, i, this);
        ndd nddVar = new ndd(new aed(vb6Var, taskCompletionSource), w35Var.r.get(), this);
        ke9 ke9Var = w35Var.y;
        ke9Var.sendMessage(ke9Var.obtainMessage(13, nddVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, hh0 hh0Var) {
        hh0Var.l();
        w35 w35Var = this.k;
        w35Var.getClass();
        ndd nddVar = new ndd(new wdd(i, hh0Var), w35Var.r.get(), this);
        ke9 ke9Var = w35Var.y;
        ke9Var.sendMessage(ke9Var.obtainMessage(4, nddVar));
    }

    public final Task e(int i, tpb tpbVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        w35 w35Var = this.k;
        w35Var.getClass();
        w35Var.c(taskCompletionSource, tpbVar.c, this);
        ndd nddVar = new ndd(new ded(i, tpbVar, taskCompletionSource, this.j), w35Var.r.get(), this);
        ke9 ke9Var = w35Var.y;
        ke9Var.sendMessage(ke9Var.obtainMessage(4, nddVar));
        return taskCompletionSource.getTask();
    }

    public q35(Context context, mo moVar, jo joVar, lpf lpfVar) {
        this(context, moVar, joVar, new p35(lpfVar, Looper.getMainLooper()));
    }
}
