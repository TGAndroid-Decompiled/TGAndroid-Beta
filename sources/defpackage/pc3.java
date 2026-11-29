package defpackage;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;
public final class pc3 implements kh5, lh5 {
    public final f46 a;
    public final Context b;
    public final kz8 c;
    public final Set d;
    public final Executor e;

    public pc3(Context context, String str, Set set, kz8 kz8Var, Executor executor) {
        this.a = new f46(new cs2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = kz8Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        nh5 nh5Var = (nh5) this.a.get();
        if (nh5Var.g(currentTimeMillis)) {
            nh5Var.e();
            return 3;
        }
        return 1;
    }

    public final Task b() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 24) {
            z = li0.j(this.b);
        } else {
            z = true;
        }
        if (!z) {
            return Tasks.forResult("");
        }
        return Tasks.call(this.e, new oc3(this, (byte) 0));
    }

    public final void c() {
        boolean z;
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            z = li0.j(this.b);
        } else {
            z = true;
        }
        if (!z) {
            Tasks.forResult(null);
            return;
        }
        Tasks.call(this.e, new oc3(this, (byte) 1));
    }
}
