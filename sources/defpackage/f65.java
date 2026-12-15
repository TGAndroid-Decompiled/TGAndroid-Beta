package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class f65 {
    public final Context a;
    public final String b;
    public final qz c;
    public final ap d;
    public final xo e;
    public final hp f;
    public final Looper g;
    public final int h;
    public final rhd i;
    public final ytf j;
    public final l65 k;

    public f65(Context context, ap apVar, xo xoVar, e65 e65Var) {
        String str;
        n7f.i(context, "Null context is not permitted.");
        n7f.i(apVar, "Api must not be null.");
        n7f.i(e65Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        n7f.i(applicationContext, "The provided context did not have an application context.");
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
        this.g = e65Var.b;
        this.f = new hp(apVar, xoVar, str);
        this.i = new rhd(this);
        l65 e = l65.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = e65Var.a;
        di9 di9Var = e.y;
        di9Var.sendMessage(di9Var.obtainMessage(7, this));
    }

    public final y37 a() {
        y37 y37Var = new y37((byte) 24);
        Set set = Collections.EMPTY_SET;
        rt rtVar = (rt) y37Var.b;
        if (rtVar == null) {
            rtVar = new rt(0);
            y37Var.b = rtVar;
        }
        rtVar.addAll(set);
        Context context = this.a;
        y37Var.d = context.getClass().getName();
        y37Var.c = context.getPackageName();
        return y37Var;
    }

    public final Task b(rq4 rq4Var) {
        n7f.i(((bid) rq4Var.b).a.b, "Listener has already been released.");
        hza hzaVar = (hza) rq4Var.c;
        n7f.i((re6) hzaVar.b, "Listener has already been released.");
        bid bidVar = (bid) rq4Var.b;
        l65 l65Var = this.k;
        l65Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        l65Var.c(taskCompletionSource, bidVar.d, this);
        zhd zhdVar = new zhd(new mid(new aid(bidVar, hzaVar), taskCompletionSource), l65Var.r.get(), this);
        di9 di9Var = l65Var.y;
        di9Var.sendMessage(di9Var.obtainMessage(8, zhdVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(re6 re6Var, int i) {
        n7f.i(re6Var, "Listener key cannot be null.");
        l65 l65Var = this.k;
        l65Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        l65Var.c(taskCompletionSource, i, this);
        zhd zhdVar = new zhd(new mid(re6Var, taskCompletionSource), l65Var.r.get(), this);
        di9 di9Var = l65Var.y;
        di9Var.sendMessage(di9Var.obtainMessage(13, zhdVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, th0 th0Var) {
        th0Var.l();
        l65 l65Var = this.k;
        l65Var.getClass();
        zhd zhdVar = new zhd(new iid(i, th0Var), l65Var.r.get(), this);
        di9 di9Var = l65Var.y;
        di9Var.sendMessage(di9Var.obtainMessage(4, zhdVar));
    }

    public final Task e(int i, eub eubVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        l65 l65Var = this.k;
        l65Var.getClass();
        l65Var.c(taskCompletionSource, eubVar.c, this);
        zhd zhdVar = new zhd(new pid(i, eubVar, taskCompletionSource, this.j), l65Var.r.get(), this);
        di9 di9Var = l65Var.y;
        di9Var.sendMessage(di9Var.obtainMessage(4, zhdVar));
        return taskCompletionSource.getTask();
    }

    public f65(Context context, ap apVar, xo xoVar, ytf ytfVar) {
        this(context, apVar, xoVar, new e65(ytfVar, Looper.getMainLooper()));
    }
}
