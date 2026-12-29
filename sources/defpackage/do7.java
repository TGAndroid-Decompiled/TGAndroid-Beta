package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
public final class do7 {
    public static final Object b = new Object();
    public static do7 c;
    public us2 a;

    public static do7 c() {
        boolean z;
        do7 do7Var;
        synchronized (b) {
            if (c != null) {
                z = true;
            } else {
                z = false;
            }
            ryh.j("MlKitContext has not been initialized", z);
            do7Var = c;
            ryh.h(do7Var);
        }
        return do7Var;
    }

    public static void d(Context context) {
        synchronized (b) {
            e(context, TaskExecutors.MAIN_THREAD);
        }
    }

    public static do7 e(Context context, Executor executor) {
        boolean z;
        do7 do7Var;
        synchronized (b) {
            if (c == null) {
                z = true;
            } else {
                z = false;
            }
            ryh.j("MlKitContext is already initialized", z);
            ?? obj = new Object();
            c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList H = new gj2(context, new kq6(MlKitComponentDiscoveryService.class, (byte) 24), (byte) 20).H();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            kp2 kp2Var = rs2.q;
            arrayList.addAll(H);
            arrayList2.add(cs2.c(context, Context.class, new Class[0]));
            arrayList2.add(cs2.c(obj, do7.class, new Class[0]));
            us2 us2Var = new us2(executor, arrayList, arrayList2, kp2Var);
            obj.a = us2Var;
            us2Var.l(true);
            do7Var = c;
        }
        return do7Var;
    }

    public final Object a(Class cls) {
        boolean z;
        if (c == this) {
            z = true;
        } else {
            z = false;
        }
        ryh.j("MlKitContext has been deleted", z);
        ryh.h(this.a);
        return this.a.b(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
