package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
public final class mm7 {
    public static final Object b = new Object();
    public static mm7 c;
    public xs2 a;

    public static mm7 c() {
        boolean z;
        mm7 mm7Var;
        synchronized (b) {
            if (c != null) {
                z = true;
            } else {
                z = false;
            }
            o5f.j("MlKitContext has not been initialized", z);
            mm7Var = c;
            o5f.h(mm7Var);
        }
        return mm7Var;
    }

    public static void d(Context context) {
        synchronized (b) {
            e(context, TaskExecutors.MAIN_THREAD);
        }
    }

    public static mm7 e(Context context, Executor executor) {
        boolean z;
        mm7 mm7Var;
        synchronized (b) {
            if (c == null) {
                z = true;
            } else {
                z = false;
            }
            o5f.j("MlKitContext is already initialized", z);
            ?? obj = new Object();
            c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList B = new i37(context, new fid(MlKitComponentDiscoveryService.class, (byte) 23), false, (byte) 15).B();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            t32 t32Var = us2.q;
            arrayList.addAll(B);
            arrayList2.add(fs2.c(context, Context.class, new Class[0]));
            arrayList2.add(fs2.c(obj, mm7.class, new Class[0]));
            xs2 xs2Var = new xs2(executor, arrayList, arrayList2, t32Var);
            obj.a = xs2Var;
            xs2Var.n(true);
            mm7Var = c;
        }
        return mm7Var;
    }

    public final Object a(Class cls) {
        boolean z;
        if (c == this) {
            z = true;
        } else {
            z = false;
        }
        o5f.j("MlKitContext has been deleted", z);
        o5f.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
