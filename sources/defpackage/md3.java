package defpackage;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;
public final class md3 implements ak5, bk5 {
    public final u66 a;
    public final Context b;
    public final v39 c;
    public final Set d;
    public final Executor e;

    public md3(Context context, String str, Set set, v39 v39Var, Executor executor) {
        this.a = new u66(new rs2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = v39Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        dk5 dk5Var = (dk5) this.a.get();
        if (dk5Var.g(currentTimeMillis)) {
            dk5Var.e();
            return 3;
        }
        return 1;
    }

    public final Task b() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 24) {
            z = oi0.k(this.b);
        } else {
            z = true;
        }
        if (!z) {
            return Tasks.forResult("");
        }
        return Tasks.call(this.e, new ld3(this, (byte) 0));
    }

    public final void c() {
        boolean z;
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            z = oi0.k(this.b);
        } else {
            z = true;
        }
        if (!z) {
            Tasks.forResult(null);
            return;
        }
        Tasks.call(this.e, new ld3(this, (byte) 1));
    }
}
