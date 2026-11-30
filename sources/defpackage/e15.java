package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class e15 {
    public final Context a;
    public final String b;
    public final gy c;
    public final yn d;
    public final vn e;
    public final go f;
    public final Looper g;
    public final int h;
    public final l9d i;
    public final rlf j;
    public final k15 k;

    public e15(Context context, yn ynVar, vn vnVar, d15 d15Var) {
        String str;
        vye.i(context, "Null context is not permitted.");
        vye.i(ynVar, "Api must not be null.");
        vye.i(d15Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        vye.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.b = str;
        this.c = i >= 31 ? new gy(context.getAttributionSource()) : null;
        this.d = ynVar;
        this.e = vnVar;
        this.g = d15Var.b;
        this.f = new go(ynVar, vnVar, str);
        this.i = new l9d(this);
        k15 e = k15.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = d15Var.a;
        jb9 jb9Var = e.y;
        jb9Var.sendMessage(jb9Var.obtainMessage(7, this));
    }

    public final vy6 a() {
        vy6 vy6Var = new vy6((byte) 24);
        Set set = Collections.EMPTY_SET;
        rs rsVar = (rs) vy6Var.b;
        if (rsVar == null) {
            rsVar = new rs(0);
            vy6Var.b = rsVar;
        }
        rsVar.addAll(set);
        Context context = this.a;
        vy6Var.d = context.getClass().getName();
        vy6Var.c = context.getPackageName();
        return vy6Var;
    }

    public final Task b(rn4 rn4Var) {
        vye.i(((v9d) rn4Var.b).a.b, "Listener has already been released.");
        z9b z9bVar = (z9b) rn4Var.c;
        vye.i((b96) z9bVar.b, "Listener has already been released.");
        v9d v9dVar = (v9d) rn4Var.b;
        k15 k15Var = this.k;
        k15Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        k15Var.c(taskCompletionSource, v9dVar.d, this);
        t9d t9dVar = new t9d(new gad(new u9d(v9dVar, z9bVar), taskCompletionSource), k15Var.r.get(), this);
        jb9 jb9Var = k15Var.y;
        jb9Var.sendMessage(jb9Var.obtainMessage(8, t9dVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(b96 b96Var, int i) {
        vye.i(b96Var, "Listener key cannot be null.");
        k15 k15Var = this.k;
        k15Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        k15Var.c(taskCompletionSource, i, this);
        t9d t9dVar = new t9d(new gad(b96Var, taskCompletionSource), k15Var.r.get(), this);
        jb9 jb9Var = k15Var.y;
        jb9Var.sendMessage(jb9Var.obtainMessage(13, t9dVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, jg0 jg0Var) {
        jg0Var.l();
        k15 k15Var = this.k;
        k15Var.getClass();
        t9d t9dVar = new t9d(new cad(i, jg0Var), k15Var.r.get(), this);
        jb9 jb9Var = k15Var.y;
        jb9Var.sendMessage(jb9Var.obtainMessage(4, t9dVar));
    }

    public final Task e(int i, mmb mmbVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        k15 k15Var = this.k;
        k15Var.getClass();
        k15Var.c(taskCompletionSource, mmbVar.c, this);
        t9d t9dVar = new t9d(new jad(i, mmbVar, taskCompletionSource, this.j), k15Var.r.get(), this);
        jb9 jb9Var = k15Var.y;
        jb9Var.sendMessage(jb9Var.obtainMessage(4, t9dVar));
        return taskCompletionSource.getTask();
    }

    public e15(Context context, yn ynVar, vn vnVar, rlf rlfVar) {
        this(context, ynVar, vnVar, new d15(rlfVar, Looper.getMainLooper()));
    }
}
