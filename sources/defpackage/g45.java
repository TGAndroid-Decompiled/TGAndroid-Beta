package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class g45 {
    public final Context a;
    public final String b;
    public final lz c;
    public final so d;
    public final po e;
    public final zo f;
    public final Looper g;
    public final int h;
    public final afd i;
    public final grf j;
    public final m45 k;

    public g45(Context context, so soVar, po poVar, f45 f45Var) {
        String str;
        r4f.i(context, "Null context is not permitted.");
        r4f.i(soVar, "Api must not be null.");
        r4f.i(f45Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        r4f.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.b = str;
        this.c = i >= 31 ? new lz(context.getAttributionSource()) : null;
        this.d = soVar;
        this.e = poVar;
        this.g = f45Var.b;
        this.f = new zo(soVar, poVar, str);
        this.i = new afd(this);
        m45 e = m45.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = f45Var.a;
        ag9 ag9Var = e.y;
        ag9Var.sendMessage(ag9Var.obtainMessage(7, this));
    }

    public final f27 a() {
        f27 f27Var = new f27((byte) 24);
        Set set = Collections.EMPTY_SET;
        kt ktVar = (kt) f27Var.b;
        if (ktVar == null) {
            ktVar = new kt(0);
            f27Var.b = ktVar;
        }
        ktVar.addAll(set);
        Context context = this.a;
        f27Var.d = context.getClass().getName();
        f27Var.c = context.getPackageName();
        return f27Var;
    }

    public final Task b(xp4 xp4Var) {
        r4f.i(((kfd) xp4Var.b).a.b, "Listener has already been released.");
        cxa cxaVar = (cxa) xp4Var.c;
        r4f.i((mc6) cxaVar.b, "Listener has already been released.");
        kfd kfdVar = (kfd) xp4Var.b;
        m45 m45Var = this.k;
        m45Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        m45Var.c(taskCompletionSource, kfdVar.d, this);
        ifd ifdVar = new ifd(new vfd(new jfd(kfdVar, cxaVar), taskCompletionSource), m45Var.r.get(), this);
        ag9 ag9Var = m45Var.y;
        ag9Var.sendMessage(ag9Var.obtainMessage(8, ifdVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(mc6 mc6Var, int i) {
        r4f.i(mc6Var, "Listener key cannot be null.");
        m45 m45Var = this.k;
        m45Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        m45Var.c(taskCompletionSource, i, this);
        ifd ifdVar = new ifd(new vfd(mc6Var, taskCompletionSource), m45Var.r.get(), this);
        ag9 ag9Var = m45Var.y;
        ag9Var.sendMessage(ag9Var.obtainMessage(13, ifdVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, mh0 mh0Var) {
        mh0Var.l();
        m45 m45Var = this.k;
        m45Var.getClass();
        ifd ifdVar = new ifd(new rfd(i, mh0Var), m45Var.r.get(), this);
        ag9 ag9Var = m45Var.y;
        ag9Var.sendMessage(ag9Var.obtainMessage(4, ifdVar));
    }

    public final Task e(int i, orb orbVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        m45 m45Var = this.k;
        m45Var.getClass();
        m45Var.c(taskCompletionSource, orbVar.c, this);
        ifd ifdVar = new ifd(new yfd(i, orbVar, taskCompletionSource, this.j), m45Var.r.get(), this);
        ag9 ag9Var = m45Var.y;
        ag9Var.sendMessage(ag9Var.obtainMessage(4, ifdVar));
        return taskCompletionSource.getTask();
    }

    public g45(Context context, so soVar, po poVar, grf grfVar) {
        this(context, soVar, poVar, new f45(grfVar, Looper.getMainLooper()));
    }
}
