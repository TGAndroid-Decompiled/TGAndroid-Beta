package defpackage;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;
public final class jc3 implements cj5, dj5 {
    public final w56 a;
    public final Context b;
    public final x19 c;
    public final Set d;
    public final Executor e;

    public jc3(Context context, String str, Set set, x19 x19Var, Executor executor) {
        this.a = new w56(new dr2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = x19Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        fj5 fj5Var = (fj5) this.a.get();
        if (fj5Var.g(currentTimeMillis)) {
            fj5Var.e();
            return 3;
        }
        return 1;
    }

    public final Task b() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 24) {
            z = ej0.k(this.b);
        } else {
            z = true;
        }
        if (!z) {
            return Tasks.forResult("");
        }
        return Tasks.call(this.e, new ic3(this, (byte) 0));
    }

    public final void c() {
        boolean z;
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            z = ej0.k(this.b);
        } else {
            z = true;
        }
        if (!z) {
            Tasks.forResult(null);
            return;
        }
        Tasks.call(this.e, new ic3(this, (byte) 1));
    }
}
