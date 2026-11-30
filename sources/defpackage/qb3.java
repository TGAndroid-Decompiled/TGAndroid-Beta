package defpackage;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;
public final class qb3 implements pg5, qg5 {
    public final k36 a;
    public final Context b;
    public final bz8 c;
    public final Set d;
    public final Executor e;

    public qb3(Context context, String str, Set set, bz8 bz8Var, Executor executor) {
        this.a = new k36(new fr2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = bz8Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        sg5 sg5Var = (sg5) this.a.get();
        if (sg5Var.g(currentTimeMillis)) {
            sg5Var.e();
            return 3;
        }
        return 1;
    }

    public final Task b() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 24) {
            z = lh0.j(this.b);
        } else {
            z = true;
        }
        if (!z) {
            return Tasks.forResult("");
        }
        return Tasks.call(this.e, new pb3(this, (byte) 0));
    }

    public final void c() {
        boolean z;
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            z = lh0.j(this.b);
        } else {
            z = true;
        }
        if (!z) {
            Tasks.forResult(null);
            return;
        }
        Tasks.call(this.e, new pb3(this, (byte) 1));
    }
}
