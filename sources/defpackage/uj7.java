package defpackage;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
public final class uj7 {
    public static final Object b = new Object();
    public static uj7 c;
    public as2 a;

    public static uj7 c() {
        boolean z;
        uj7 uj7Var;
        synchronized (b) {
            if (c != null) {
                z = true;
            } else {
                z = false;
            }
            t1f.j("MlKitContext has not been initialized", z);
            uj7Var = c;
            t1f.h(uj7Var);
        }
        return uj7Var;
    }

    public static uj7 d(Context context, Executor executor) {
        boolean z;
        uj7 uj7Var;
        synchronized (b) {
            if (c == null) {
                z = true;
            } else {
                z = false;
            }
            t1f.j("MlKitContext is already initialized", z);
            ?? obj = new Object();
            c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList G = new t07(context, new qr9(MlKitComponentDiscoveryService.class, (byte) 23), false, (byte) 16).G();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            x22 x22Var = xr2.q;
            arrayList.addAll(G);
            arrayList2.add(ir2.c(context, Context.class, new Class[0]));
            arrayList2.add(ir2.c(obj, uj7.class, new Class[0]));
            as2 as2Var = new as2(executor, arrayList, arrayList2, x22Var);
            obj.a = as2Var;
            as2Var.l(true);
            uj7Var = c;
        }
        return uj7Var;
    }

    public final Object a(Class cls) {
        boolean z;
        if (c == this) {
            z = true;
        } else {
            z = false;
        }
        t1f.j("MlKitContext has been deleted", z);
        t1f.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
