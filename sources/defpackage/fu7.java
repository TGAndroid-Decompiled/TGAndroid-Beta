package defpackage;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
public final class fu7 {
    public static final Object b = new Object();
    public static fu7 c;
    public qv2 a;

    public static fu7 c() {
        boolean z;
        fu7 fu7Var;
        synchronized (b) {
            if (c != null) {
                z = true;
            } else {
                z = false;
            }
            zkf.j("MlKitContext has not been initialized", z);
            fu7Var = c;
            zkf.h(fu7Var);
        }
        return fu7Var;
    }

    public static fu7 d(Context context, Executor executor) {
        boolean z;
        fu7 fu7Var;
        synchronized (b) {
            if (c == null) {
                z = true;
            } else {
                z = false;
            }
            zkf.j("MlKitContext is already initialized", z);
            ?? obj = new Object();
            c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList m = new ab7(context, new ew6(MlKitComponentDiscoveryService.class), (byte) 16).m();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            gs2 gs2Var = nv2.q;
            arrayList.addAll(m);
            arrayList2.add(yu2.c(context, Context.class, new Class[0]));
            arrayList2.add(yu2.c(obj, fu7.class, new Class[0]));
            qv2 qv2Var = new qv2(executor, arrayList, arrayList2, gs2Var);
            obj.a = qv2Var;
            qv2Var.m(true);
            fu7Var = c;
        }
        return fu7Var;
    }

    public final Object a(Class cls) {
        boolean z;
        if (c == this) {
            z = true;
        } else {
            z = false;
        }
        zkf.j("MlKitContext has been deleted", z);
        zkf.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
