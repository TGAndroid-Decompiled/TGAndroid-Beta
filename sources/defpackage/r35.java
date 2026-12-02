package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class r35 {
    public final Context a;
    public final String b;
    public final fz c;
    public final mo d;
    public final jo e;
    public final to f;
    public final Looper g;
    public final int h;
    public final gdd i;
    public final mpf j;
    public final x35 k;

    public r35(Context context, mo moVar, jo joVar, q35 q35Var) {
        String str;
        v2f.i(context, "Null context is not permitted.");
        v2f.i(moVar, "Api must not be null.");
        v2f.i(q35Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        v2f.i(applicationContext, "The provided context did not have an application context.");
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
        this.g = q35Var.b;
        this.f = new to(moVar, joVar, str);
        this.i = new gdd(this);
        x35 e = x35.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = q35Var.a;
        le9 le9Var = e.y;
        le9Var.sendMessage(le9Var.obtainMessage(7, this));
    }

    public final o17 a() {
        o17 o17Var = new o17((byte) 24);
        Set set = Collections.EMPTY_SET;
        dt dtVar = (dt) o17Var.b;
        if (dtVar == null) {
            dtVar = new dt(0);
            o17Var.b = dtVar;
        }
        dtVar.addAll(set);
        Context context = this.a;
        o17Var.d = context.getClass().getName();
        o17Var.c = context.getPackageName();
        return o17Var;
    }

    public final Task b(tp4 tp4Var) {
        v2f.i(((qdd) tp4Var.b).a.b, "Listener has already been released.");
        jpb jpbVar = (jpb) tp4Var.c;
        v2f.i((wb6) jpbVar.b, "Listener has already been released.");
        qdd qddVar = (qdd) tp4Var.b;
        x35 x35Var = this.k;
        x35Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        x35Var.c(taskCompletionSource, qddVar.d, this);
        odd oddVar = new odd(new bed(new pdd(qddVar, jpbVar), taskCompletionSource), x35Var.r.get(), this);
        le9 le9Var = x35Var.y;
        le9Var.sendMessage(le9Var.obtainMessage(8, oddVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(wb6 wb6Var, int i) {
        v2f.i(wb6Var, "Listener key cannot be null.");
        x35 x35Var = this.k;
        x35Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        x35Var.c(taskCompletionSource, i, this);
        odd oddVar = new odd(new bed(wb6Var, taskCompletionSource), x35Var.r.get(), this);
        le9 le9Var = x35Var.y;
        le9Var.sendMessage(le9Var.obtainMessage(13, oddVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, hh0 hh0Var) {
        hh0Var.l();
        x35 x35Var = this.k;
        x35Var.getClass();
        odd oddVar = new odd(new xdd(i, hh0Var), x35Var.r.get(), this);
        le9 le9Var = x35Var.y;
        le9Var.sendMessage(le9Var.obtainMessage(4, oddVar));
    }

    public final Task e(int i, upb upbVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        x35 x35Var = this.k;
        x35Var.getClass();
        x35Var.c(taskCompletionSource, upbVar.c, this);
        odd oddVar = new odd(new eed(i, upbVar, taskCompletionSource, this.j), x35Var.r.get(), this);
        le9 le9Var = x35Var.y;
        le9Var.sendMessage(le9Var.obtainMessage(4, oddVar));
        return taskCompletionSource.getTask();
    }

    public r35(Context context, mo moVar, jo joVar, mpf mpfVar) {
        this(context, moVar, joVar, new q35(mpfVar, Looper.getMainLooper()));
    }
}
