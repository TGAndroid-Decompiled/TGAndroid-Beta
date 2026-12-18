package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
public final class ts7 {
    public static final Object b = new Object();
    public static ts7 c;
    public nu2 a;

    public static ts7 c() {
        boolean z;
        ts7 ts7Var;
        synchronized (b) {
            if (c != null) {
                z = true;
            } else {
                z = false;
            }
            mif.j("MlKitContext has not been initialized", z);
            ts7Var = c;
            mif.h(ts7Var);
        }
        return ts7Var;
    }

    public static void d(Context context) {
        synchronized (b) {
            e(context, TaskExecutors.MAIN_THREAD);
        }
    }

    public static ts7 e(Context context, Executor executor) {
        boolean z;
        ts7 ts7Var;
        synchronized (b) {
            if (c == null) {
                z = true;
            } else {
                z = false;
            }
            mif.j("MlKitContext is already initialized", z);
            ?? obj = new Object();
            c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList p = new yk2(context, new uu6(MlKitComponentDiscoveryService.class), (byte) 17).p();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            dr2 dr2Var = ku2.q;
            arrayList.addAll(p);
            arrayList2.add(vt2.c(context, Context.class, new Class[0]));
            arrayList2.add(vt2.c(obj, ts7.class, new Class[0]));
            nu2 nu2Var = new nu2(executor, arrayList, arrayList2, dr2Var);
            obj.a = nu2Var;
            nu2Var.m(true);
            ts7Var = c;
        }
        return ts7Var;
    }

    public final Object a(Class cls) {
        boolean z;
        if (c == this) {
            z = true;
        } else {
            z = false;
        }
        mif.j("MlKitContext has been deleted", z);
        mif.h(this.a);
        return this.a.b(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
