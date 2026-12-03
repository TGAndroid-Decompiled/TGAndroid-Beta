package defpackage;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;
public final class hd3 implements mj5, nj5 {
    public final g66 a;
    public final Context b;
    public final f29 c;
    public final Set d;
    public final Executor e;

    public hd3(Context context, String str, Set set, f29 f29Var, Executor executor) {
        this.a = new g66(new ns2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = f29Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        pj5 pj5Var = (pj5) this.a.get();
        if (pj5Var.g(currentTimeMillis)) {
            pj5Var.e();
            return 3;
        }
        return 1;
    }

    public final Task b() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 24) {
            z = ji0.k(this.b);
        } else {
            z = true;
        }
        if (!z) {
            return Tasks.forResult("");
        }
        return Tasks.call(this.e, new gd3(this, (byte) 0));
    }

    public final void c() {
        boolean z;
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            z = ji0.k(this.b);
        } else {
            z = true;
        }
        if (!z) {
            Tasks.forResult(null);
            return;
        }
        Tasks.call(this.e, new gd3(this, (byte) 1));
    }
}
