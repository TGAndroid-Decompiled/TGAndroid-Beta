package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class d65 {
    public final Context a;
    public final String b;
    public final qz c;
    public final ap d;
    public final xo e;
    public final hp f;
    public final Looper g;
    public final int h;
    public final phd i;
    public final wtf j;
    public final j65 k;

    public d65(Context context, ap apVar, xo xoVar, c65 c65Var) {
        String str;
        l7f.i(context, "Null context is not permitted.");
        l7f.i(apVar, "Api must not be null.");
        l7f.i(c65Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        l7f.i(applicationContext, "The provided context did not have an application context.");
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
        this.g = c65Var.b;
        this.f = new hp(apVar, xoVar, str);
        this.i = new phd(this);
        j65 e = j65.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = c65Var.a;
        bi9 bi9Var = e.y;
        bi9Var.sendMessage(bi9Var.obtainMessage(7, this));
    }

    public final w37 a() {
        w37 w37Var = new w37((byte) 24);
        Set set = Collections.EMPTY_SET;
        rt rtVar = (rt) w37Var.b;
        if (rtVar == null) {
            rtVar = new rt(0);
            w37Var.b = rtVar;
        }
        rtVar.addAll(set);
        Context context = this.a;
        w37Var.d = context.getClass().getName();
        w37Var.c = context.getPackageName();
        return w37Var;
    }

    public final Task b(rq4 rq4Var) {
        l7f.i(((zhd) rq4Var.b).a.b, "Listener has already been released.");
        fza fzaVar = (fza) rq4Var.c;
        l7f.i((pe6) fzaVar.b, "Listener has already been released.");
        zhd zhdVar = (zhd) rq4Var.b;
        j65 j65Var = this.k;
        j65Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        j65Var.c(taskCompletionSource, zhdVar.d, this);
        xhd xhdVar = new xhd(new kid(new yhd(zhdVar, fzaVar), taskCompletionSource), j65Var.r.get(), this);
        bi9 bi9Var = j65Var.y;
        bi9Var.sendMessage(bi9Var.obtainMessage(8, xhdVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(pe6 pe6Var, int i) {
        l7f.i(pe6Var, "Listener key cannot be null.");
        j65 j65Var = this.k;
        j65Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        j65Var.c(taskCompletionSource, i, this);
        xhd xhdVar = new xhd(new kid(pe6Var, taskCompletionSource), j65Var.r.get(), this);
        bi9 bi9Var = j65Var.y;
        bi9Var.sendMessage(bi9Var.obtainMessage(13, xhdVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, th0 th0Var) {
        th0Var.l();
        j65 j65Var = this.k;
        j65Var.getClass();
        xhd xhdVar = new xhd(new gid(i, th0Var), j65Var.r.get(), this);
        bi9 bi9Var = j65Var.y;
        bi9Var.sendMessage(bi9Var.obtainMessage(4, xhdVar));
    }

    public final Task e(int i, bub bubVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        j65 j65Var = this.k;
        j65Var.getClass();
        j65Var.c(taskCompletionSource, bubVar.c, this);
        xhd xhdVar = new xhd(new nid(i, bubVar, taskCompletionSource, this.j), j65Var.r.get(), this);
        bi9 bi9Var = j65Var.y;
        bi9Var.sendMessage(bi9Var.obtainMessage(4, xhdVar));
        return taskCompletionSource.getTask();
    }

    public d65(Context context, ap apVar, xo xoVar, wtf wtfVar) {
        this(context, apVar, xoVar, new c65(wtfVar, Looper.getMainLooper()));
    }
}
