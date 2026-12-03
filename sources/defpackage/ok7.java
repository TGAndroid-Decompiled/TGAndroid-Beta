package defpackage;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
public final class ok7 {
    public static final Object b = new Object();
    public static ok7 c;
    public ns2 a;

    public static ok7 c() {
        boolean z;
        ok7 ok7Var;
        synchronized (b) {
            if (c != null) {
                z = true;
            } else {
                z = false;
            }
            u2f.j("MlKitContext has not been initialized", z);
            ok7Var = c;
            u2f.h(ok7Var);
        }
        return ok7Var;
    }

    public static ok7 d(Context context, Executor executor) {
        boolean z;
        ok7 ok7Var;
        synchronized (b) {
            if (c == null) {
                z = true;
            } else {
                z = false;
            }
            u2f.j("MlKitContext is already initialized", z);
            ?? obj = new Object();
            c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList C = new m17(context, new ks9(MlKitComponentDiscoveryService.class, (byte) 22), false, (byte) 16).C();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            k32 k32Var = ks2.q;
            arrayList.addAll(C);
            arrayList2.add(vr2.c(context, Context.class, new Class[0]));
            arrayList2.add(vr2.c(obj, ok7.class, new Class[0]));
            ns2 ns2Var = new ns2(executor, arrayList, arrayList2, k32Var);
            obj.a = ns2Var;
            ns2Var.l(true);
            ok7Var = c;
        }
        return ok7Var;
    }

    public final Object a(Class cls) {
        boolean z;
        if (c == this) {
            z = true;
        } else {
            z = false;
        }
        u2f.j("MlKitContext has been deleted", z);
        u2f.h(this.a);
        return this.a.b(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
