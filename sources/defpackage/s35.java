package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class s35 {
    public final Context a;
    public final String b;
    public final gz c;
    public final no d;
    public final ko e;
    public final uo f;
    public final Looper g;
    public final int h;
    public final fdd i;
    public final lpf j;
    public final y35 k;

    public s35(Context context, no noVar, ko koVar, r35 r35Var) {
        String str;
        u2f.i(context, "Null context is not permitted.");
        u2f.i(noVar, "Api must not be null.");
        u2f.i(r35Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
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
        this.c = i >= 31 ? new gz(context.getAttributionSource()) : null;
        this.d = noVar;
        this.e = koVar;
        this.g = r35Var.b;
        this.f = new uo(noVar, koVar, str);
        this.i = new fdd(this);
        y35 e = y35.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = r35Var.a;
        le9 le9Var = e.y;
        le9Var.sendMessage(le9Var.obtainMessage(7, this));
    }

    public final p17 a() {
        p17 p17Var = new p17((byte) 24);
        Set set = Collections.EMPTY_SET;
        et etVar = (et) p17Var.b;
        if (etVar == null) {
            etVar = new et(0);
            p17Var.b = etVar;
        }
        etVar.addAll(set);
        Context context = this.a;
        p17Var.d = context.getClass().getName();
        p17Var.c = context.getPackageName();
        return p17Var;
    }

    public final Task b(up4 up4Var) {
        u2f.i(((pdd) up4Var.b).a.b, "Listener has already been released.");
        jpb jpbVar = (jpb) up4Var.c;
        u2f.i((xb6) jpbVar.b, "Listener has already been released.");
        pdd pddVar = (pdd) up4Var.b;
        y35 y35Var = this.k;
        y35Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        y35Var.c(taskCompletionSource, pddVar.d, this);
        ndd nddVar = new ndd(new aed(new odd(pddVar, jpbVar), taskCompletionSource), y35Var.r.get(), this);
        le9 le9Var = y35Var.y;
        le9Var.sendMessage(le9Var.obtainMessage(8, nddVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(xb6 xb6Var, int i) {
        u2f.i(xb6Var, "Listener key cannot be null.");
        y35 y35Var = this.k;
        y35Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        y35Var.c(taskCompletionSource, i, this);
        ndd nddVar = new ndd(new aed(xb6Var, taskCompletionSource), y35Var.r.get(), this);
        le9 le9Var = y35Var.y;
        le9Var.sendMessage(le9Var.obtainMessage(13, nddVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, ih0 ih0Var) {
        ih0Var.l();
        y35 y35Var = this.k;
        y35Var.getClass();
        ndd nddVar = new ndd(new wdd(i, ih0Var), y35Var.r.get(), this);
        le9 le9Var = y35Var.y;
        le9Var.sendMessage(le9Var.obtainMessage(4, nddVar));
    }

    public final Task e(int i, upb upbVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        y35 y35Var = this.k;
        y35Var.getClass();
        y35Var.c(taskCompletionSource, upbVar.c, this);
        ndd nddVar = new ndd(new ded(i, upbVar, taskCompletionSource, this.j), y35Var.r.get(), this);
        le9 le9Var = y35Var.y;
        le9Var.sendMessage(le9Var.obtainMessage(4, nddVar));
        return taskCompletionSource.getTask();
    }

    public s35(Context context, no noVar, ko koVar, lpf lpfVar) {
        this(context, noVar, koVar, new r35(lpfVar, Looper.getMainLooper()));
    }
}
