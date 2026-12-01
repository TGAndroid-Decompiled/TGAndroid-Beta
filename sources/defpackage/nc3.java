package defpackage;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;
public final class nc3 implements qi5, ri5 {
    public final k56 a;
    public final Context b;
    public final k19 c;
    public final Set d;
    public final Executor e;

    public nc3(Context context, String str, Set set, k19 k19Var, Executor executor) {
        this.a = new k56(new zr2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = k19Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        ti5 ti5Var = (ti5) this.a.get();
        if (ti5Var.g(currentTimeMillis)) {
            ti5Var.e();
            return 3;
        }
        return 1;
    }

    public final Task b() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 24) {
            z = vh0.k(this.b);
        } else {
            z = true;
        }
        if (!z) {
            return Tasks.forResult("");
        }
        return Tasks.call(this.e, new mc3(this, (byte) 0));
    }

    public final void c() {
        boolean z;
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            z = vh0.k(this.b);
        } else {
            z = true;
        }
        if (!z) {
            Tasks.forResult(null);
            return;
        }
        Tasks.call(this.e, new mc3(this, (byte) 1));
    }
}
