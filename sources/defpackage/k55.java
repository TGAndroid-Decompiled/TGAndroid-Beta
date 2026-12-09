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
    public final rz c;
    public final zo d;
    public final wo e;
    public final gp f;
    public final Looper g;
    public final int h;
    public final tfd i;
    public final zrf j;
    public final q55 k;

    public k55(Context context, zo zoVar, wo woVar, j55 j55Var) {
        String str;
        o5f.i(context, "Null context is not permitted.");
        o5f.i(zoVar, "Api must not be null.");
        o5f.i(j55Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        o5f.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.b = str;
        this.c = i >= 31 ? new rz(context.getAttributionSource()) : null;
        this.d = zoVar;
        this.e = woVar;
        this.g = j55Var.b;
        this.f = new gp(zoVar, woVar, str);
        this.i = new tfd(this);
        q55 e = q55.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = j55Var.a;
        eh9 eh9Var = e.y;
        eh9Var.sendMessage(eh9Var.obtainMessage(7, this));
    }

    public final j37 a() {
        j37 j37Var = new j37((byte) 24);
        Set set = Collections.EMPTY_SET;
        qt qtVar = (qt) j37Var.b;
        if (qtVar == null) {
            qtVar = new qt(0);
            j37Var.b = qtVar;
        }
        qtVar.addAll(set);
        Context context = this.a;
        j37Var.d = context.getClass().getName();
        j37Var.c = context.getPackageName();
        return j37Var;
    }

    public final Task b(dq4 dq4Var) {
        o5f.i(((dgd) dq4Var.b).a.b, "Listener has already been released.");
        yxa yxaVar = (yxa) dq4Var.c;
        o5f.i((rd6) yxaVar.b, "Listener has already been released.");
        dgd dgdVar = (dgd) dq4Var.b;
        q55 q55Var = this.k;
        q55Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        q55Var.c(taskCompletionSource, dgdVar.d, this);
        bgd bgdVar = new bgd(new ogd(new cgd(dgdVar, yxaVar), taskCompletionSource), q55Var.r.get(), this);
        eh9 eh9Var = q55Var.y;
        eh9Var.sendMessage(eh9Var.obtainMessage(8, bgdVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(rd6 rd6Var, int i) {
        o5f.i(rd6Var, "Listener key cannot be null.");
        q55 q55Var = this.k;
        q55Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        q55Var.c(taskCompletionSource, i, this);
        bgd bgdVar = new bgd(new ogd(rd6Var, taskCompletionSource), q55Var.r.get(), this);
        eh9 eh9Var = q55Var.y;
        eh9Var.sendMessage(eh9Var.obtainMessage(13, bgdVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, sh0 sh0Var) {
        sh0Var.l();
        q55 q55Var = this.k;
        q55Var.getClass();
        bgd bgdVar = new bgd(new kgd(i, sh0Var), q55Var.r.get(), this);
        eh9 eh9Var = q55Var.y;
        eh9Var.sendMessage(eh9Var.obtainMessage(4, bgdVar));
    }

    public final Task e(int i, jsb jsbVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        q55 q55Var = this.k;
        q55Var.getClass();
        q55Var.c(taskCompletionSource, jsbVar.c, this);
        bgd bgdVar = new bgd(new rgd(i, jsbVar, taskCompletionSource, this.j), q55Var.r.get(), this);
        eh9 eh9Var = q55Var.y;
        eh9Var.sendMessage(eh9Var.obtainMessage(4, bgdVar));
        return taskCompletionSource.getTask();
    }

    public k55(Context context, zo zoVar, wo woVar, zrf zrfVar) {
        this(context, zoVar, woVar, new j55(zrfVar, Looper.getMainLooper()));
    }
}
