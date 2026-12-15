package defpackage;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;
public final class de3 implements am5, bm5 {
    public final x86 a;
    public final Context b;
    public final a69 c;
    public final Set d;
    public final Executor e;

    public de3(Context context, String str, Set set, a69 a69Var, Executor executor) {
        this.a = new x86(new ht2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = a69Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        dm5 dm5Var = (dm5) this.a.get();
        if (dm5Var.g(currentTimeMillis)) {
            dm5Var.e();
            return 3;
        }
        return 1;
    }

    public final Task b() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 24) {
            z = ui0.k(this.b);
        } else {
            z = true;
        }
        if (!z) {
            return Tasks.forResult("");
        }
        return Tasks.call(this.e, new ce3(this, (byte) 0));
    }

    public final void c() {
        boolean z;
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            z = ui0.k(this.b);
        } else {
            z = true;
        }
        if (!z) {
            Tasks.forResult(null);
            return;
        }
        Tasks.call(this.e, new ce3(this, (byte) 1));
    }
}
