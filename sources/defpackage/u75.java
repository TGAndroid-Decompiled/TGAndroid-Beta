package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
public abstract class u75 {
    public final Context a;
    public final String b;
    public final g00 c;
    public final mp d;
    public final jp e;
    public final tp f;
    public final Looper g;
    public final int h;
    public final b8g i;
    public final ll2 j;
    public final a85 k;

    public u75(Context context, mp mpVar, jp jpVar, t75 t75Var) {
        String str;
        ryh.i(context, "Null context is not permitted.");
        ryh.i(mpVar, "Api must not be null.");
        ryh.i(t75Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        ryh.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.b = str;
        this.c = i >= 31 ? new g00(context.getAttributionSource()) : null;
        this.d = mpVar;
        this.e = jpVar;
        this.g = t75Var.b;
        this.f = new tp(mpVar, jpVar, str);
        this.i = new b8g(this);
        a85 e = a85.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = t75Var.a;
        yi9 yi9Var = e.y;
        yi9Var.sendMessage(yi9Var.obtainMessage(7, this));
    }

    public final cl2 a() {
        cl2 cl2Var = new cl2((byte) 0, false);
        Set set = Collections.EMPTY_SET;
        du duVar = (du) cl2Var.b;
        if (duVar == null) {
            duVar = new du(0);
            cl2Var.b = duVar;
        }
        duVar.addAll(set);
        Context context = this.a;
        cl2Var.d = context.getClass().getName();
        cl2Var.c = context.getPackageName();
        return cl2Var;
    }

    public final Task b(ey3 ey3Var) {
        ryh.i(((l8g) ey3Var.b).a.b, "Listener has already been released.");
        ul9 ul9Var = (ul9) ey3Var.c;
        ryh.i((xe6) ul9Var.b, "Listener has already been released.");
        l8g l8gVar = (l8g) ey3Var.b;
        a85 a85Var = this.k;
        a85Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a85Var.c(taskCompletionSource, l8gVar.d, this);
        j8g j8gVar = new j8g(new w8g(new k8g(l8gVar, ul9Var), taskCompletionSource), a85Var.r.get(), this);
        yi9 yi9Var = a85Var.y;
        yi9Var.sendMessage(yi9Var.obtainMessage(8, j8gVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(xe6 xe6Var, int i) {
        ryh.i(xe6Var, "Listener key cannot be null.");
        a85 a85Var = this.k;
        a85Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a85Var.c(taskCompletionSource, i, this);
        j8g j8gVar = new j8g(new w8g(xe6Var, taskCompletionSource), a85Var.r.get(), this);
        yi9 yi9Var = a85Var.y;
        yi9Var.sendMessage(yi9Var.obtainMessage(13, j8gVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, ji0 ji0Var) {
        ji0Var.l();
        a85 a85Var = this.k;
        a85Var.getClass();
        j8g j8gVar = new j8g(new s8g(i, ji0Var), a85Var.r.get(), this);
        yi9 yi9Var = a85Var.y;
        yi9Var.sendMessage(yi9Var.obtainMessage(4, j8gVar));
    }

    public final Task e(int i, uhe uheVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a85 a85Var = this.k;
        a85Var.getClass();
        a85Var.c(taskCompletionSource, uheVar.c, this);
        j8g j8gVar = new j8g(new z8g(i, uheVar, taskCompletionSource, this.j), a85Var.r.get(), this);
        yi9 yi9Var = a85Var.y;
        yi9Var.sendMessage(yi9Var.obtainMessage(4, j8gVar));
        return taskCompletionSource.getTask();
    }

    public u75(Context context, mp mpVar, jp jpVar, ll2 ll2Var) {
        this(context, mpVar, jpVar, new t75(ll2Var, Looper.getMainLooper()));
    }
}
