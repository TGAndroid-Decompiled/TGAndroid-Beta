package defpackage;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;
public final class gd3 implements lj5, mj5 {
    public final f66 a;
    public final Context b;
    public final f29 c;
    public final Set d;
    public final Executor e;

    public gd3(Context context, String str, Set set, f29 f29Var, Executor executor) {
        this.a = new f66(new ms2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = f29Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        oj5 oj5Var = (oj5) this.a.get();
        if (oj5Var.g(currentTimeMillis)) {
            oj5Var.e();
            return 3;
        }
        return 1;
    }

    public final Task b() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 24) {
            z = ii0.k(this.b);
        } else {
            z = true;
        }
        if (!z) {
            return Tasks.forResult("");
        }
        return Tasks.call(this.e, new fd3(this, (byte) 0));
    }

    public final void c() {
        boolean z;
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            z = ii0.k(this.b);
        } else {
            z = true;
        }
        if (!z) {
            Tasks.forResult(null);
            return;
        }
        Tasks.call(this.e, new fd3(this, (byte) 1));
    }
}
