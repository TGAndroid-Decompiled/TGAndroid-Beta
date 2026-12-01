package defpackage;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
public final class vj7 {
    public static final Object b = new Object();
    public static vj7 c;
    public as2 a;

    public static vj7 c() {
        boolean z;
        vj7 vj7Var;
        synchronized (b) {
            if (c != null) {
                z = true;
            } else {
                z = false;
            }
            w1f.j("MlKitContext has not been initialized", z);
            vj7Var = c;
            w1f.h(vj7Var);
        }
        return vj7Var;
    }

    public static vj7 d(Context context, Executor executor) {
        boolean z;
        vj7 vj7Var;
        synchronized (b) {
            if (c == null) {
                z = true;
            } else {
                z = false;
            }
            w1f.j("MlKitContext is already initialized", z);
            ?? obj = new Object();
            c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList G = new u07(context, new tr9(MlKitComponentDiscoveryService.class, (byte) 23), false, (byte) 16).G();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            x22 x22Var = xr2.q;
            arrayList.addAll(G);
            arrayList2.add(ir2.c(context, Context.class, new Class[0]));
            arrayList2.add(ir2.c(obj, vj7.class, new Class[0]));
            as2 as2Var = new as2(executor, arrayList, arrayList2, x22Var);
            obj.a = as2Var;
            as2Var.l(true);
            vj7Var = c;
        }
        return vj7Var;
    }

    public final Object a(Class cls) {
        boolean z;
        if (c == this) {
            z = true;
        } else {
            z = false;
        }
        w1f.j("MlKitContext has been deleted", z);
        w1f.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
