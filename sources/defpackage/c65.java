package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class c65 {
    public final Context a;
    public final String b;
    public final qz c;
    public final ap d;
    public final xo e;
    public final hp f;
    public final Looper g;
    public final int h;
    public final nhd i;
    public final utf j;
    public final i65 k;

    public c65(Context context, ap apVar, xo xoVar, b65 b65Var) {
        String str;
        j7f.i(context, "Null context is not permitted.");
        j7f.i(apVar, "Api must not be null.");
        j7f.i(b65Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        j7f.i(applicationContext, "The provided context did not have an application context.");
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
        this.g = b65Var.b;
        this.f = new hp(apVar, xoVar, str);
        this.i = new nhd(this);
        i65 e = i65.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = b65Var.a;
        ai9 ai9Var = e.y;
        ai9Var.sendMessage(ai9Var.obtainMessage(7, this));
    }

    public final v37 a() {
        v37 v37Var = new v37((byte) 24);
        Set set = Collections.EMPTY_SET;
        rt rtVar = (rt) v37Var.b;
        if (rtVar == null) {
            rtVar = new rt(0);
            v37Var.b = rtVar;
        }
        rtVar.addAll(set);
        Context context = this.a;
        v37Var.d = context.getClass().getName();
        v37Var.c = context.getPackageName();
        return v37Var;
    }

    public final Task b(qq4 qq4Var) {
        j7f.i(((xhd) qq4Var.b).a.b, "Listener has already been released.");
        eza ezaVar = (eza) qq4Var.c;
        j7f.i((oe6) ezaVar.b, "Listener has already been released.");
        xhd xhdVar = (xhd) qq4Var.b;
        i65 i65Var = this.k;
        i65Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        i65Var.c(taskCompletionSource, xhdVar.d, this);
        vhd vhdVar = new vhd(new iid(new whd(xhdVar, ezaVar), taskCompletionSource), i65Var.r.get(), this);
        ai9 ai9Var = i65Var.y;
        ai9Var.sendMessage(ai9Var.obtainMessage(8, vhdVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(oe6 oe6Var, int i) {
        j7f.i(oe6Var, "Listener key cannot be null.");
        i65 i65Var = this.k;
        i65Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        i65Var.c(taskCompletionSource, i, this);
        vhd vhdVar = new vhd(new iid(oe6Var, taskCompletionSource), i65Var.r.get(), this);
        ai9 ai9Var = i65Var.y;
        ai9Var.sendMessage(ai9Var.obtainMessage(13, vhdVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, th0 th0Var) {
        th0Var.l();
        i65 i65Var = this.k;
        i65Var.getClass();
        vhd vhdVar = new vhd(new eid(i, th0Var), i65Var.r.get(), this);
        ai9 ai9Var = i65Var.y;
        ai9Var.sendMessage(ai9Var.obtainMessage(4, vhdVar));
    }

    public final Task e(int i, ytb ytbVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        i65 i65Var = this.k;
        i65Var.getClass();
        i65Var.c(taskCompletionSource, ytbVar.c, this);
        vhd vhdVar = new vhd(new lid(i, ytbVar, taskCompletionSource, this.j), i65Var.r.get(), this);
        ai9 ai9Var = i65Var.y;
        ai9Var.sendMessage(ai9Var.obtainMessage(4, vhdVar));
        return taskCompletionSource.getTask();
    }

    public c65(Context context, ap apVar, xo xoVar, utf utfVar) {
        this(context, apVar, xoVar, new b65(utfVar, Looper.getMainLooper()));
    }
}
