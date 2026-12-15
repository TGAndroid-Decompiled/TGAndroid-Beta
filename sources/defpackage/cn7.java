package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
public final class cn7 {
    public static final Object b = new Object();
    public static cn7 c;
    public it2 a;

    public static cn7 c() {
        boolean z;
        cn7 cn7Var;
        synchronized (b) {
            if (c != null) {
                z = true;
            } else {
                z = false;
            }
            n7f.j("MlKitContext has not been initialized", z);
            cn7Var = c;
            n7f.h(cn7Var);
        }
        return cn7Var;
    }

    public static void d(Context context) {
        synchronized (b) {
            e(context, TaskExecutors.MAIN_THREAD);
        }
    }

    public static cn7 e(Context context, Executor executor) {
        boolean z;
        cn7 cn7Var;
        synchronized (b) {
            if (c == null) {
                z = true;
            } else {
                z = false;
            }
            n7f.j("MlKitContext is already initialized", z);
            ?? obj = new Object();
            c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList A = new x37(context, new pv2(MlKitComponentDiscoveryService.class), false, (byte) 15).A();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            p32 p32Var = ft2.q;
            arrayList.addAll(A);
            arrayList2.add(qs2.c(context, Context.class, new Class[0]));
            arrayList2.add(qs2.c(obj, cn7.class, new Class[0]));
            it2 it2Var = new it2(executor, arrayList, arrayList2, p32Var);
            obj.a = it2Var;
            it2Var.n(true);
            cn7Var = c;
        }
        return cn7Var;
    }

    public final Object a(Class cls) {
        boolean z;
        if (c == this) {
            z = true;
        } else {
            z = false;
        }
        n7f.j("MlKitContext has been deleted", z);
        n7f.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
