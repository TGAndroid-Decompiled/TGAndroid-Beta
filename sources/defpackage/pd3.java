package defpackage;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;
public final class pd3 implements dl5, el5 {
    public final z76 a;
    public final Context b;
    public final v49 c;
    public final Set d;
    public final Executor e;

    public pd3(Context context, String str, Set set, v49 v49Var, Executor executor) {
        this.a = new z76(new vs2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = v49Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        gl5 gl5Var = (gl5) this.a.get();
        if (gl5Var.g(currentTimeMillis)) {
            gl5Var.e();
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
        return Tasks.call(this.e, new od3(this, (byte) 0));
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
        Tasks.call(this.e, new od3(this, (byte) 1));
    }
}
