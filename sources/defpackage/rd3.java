package defpackage;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;
public final class rd3 implements el5, fl5 {
    public final b86 a;
    public final Context b;
    public final g59 c;
    public final Set d;
    public final Executor e;

    public rd3(Context context, String str, Set set, g59 g59Var, Executor executor) {
        this.a = new b86(new ws2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = g59Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        hl5 hl5Var = (hl5) this.a.get();
        if (hl5Var.g(currentTimeMillis)) {
            hl5Var.e();
            return 3;
        }
        return 1;
    }

    public final Task b() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 24) {
            z = ti0.k(this.b);
        } else {
            z = true;
        }
        if (!z) {
            return Tasks.forResult("");
        }
        return Tasks.call(this.e, new qd3(this, (byte) 0));
    }

    public final void c() {
        boolean z;
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            z = ti0.k(this.b);
        } else {
            z = true;
        }
        if (!z) {
            Tasks.forResult(null);
            return;
        }
        Tasks.call(this.e, new qd3(this, (byte) 1));
    }
}
