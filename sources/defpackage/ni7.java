package defpackage;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
public final class ni7 {
    public static final Object b = new Object();
    public static ni7 c;
    public ds2 a;

    public static ni7 c() {
        boolean z;
        ni7 ni7Var;
        synchronized (b) {
            if (c != null) {
                z = true;
            } else {
                z = false;
            }
            hze.j("MlKitContext has not been initialized", z);
            ni7Var = c;
            hze.h(ni7Var);
        }
        return ni7Var;
    }

    public static ni7 d(Context context, Executor executor) {
        boolean z;
        ni7 ni7Var;
        synchronized (b) {
            if (c == null) {
                z = true;
            } else {
                z = false;
            }
            hze.j("MlKitContext is already initialized", z);
            ?? obj = new Object();
            c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList p = new nz6(context, new rk6(MlKitComponentDiscoveryService.class, (byte) 19), (byte) 16).p();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            d32 d32Var = as2.q;
            arrayList.addAll(p);
            arrayList2.add(lr2.c(context, Context.class, new Class[0]));
            arrayList2.add(lr2.c(obj, ni7.class, new Class[0]));
            ds2 ds2Var = new ds2(executor, arrayList, arrayList2, d32Var);
            obj.a = ds2Var;
            ds2Var.n(true);
            ni7Var = c;
        }
        return ni7Var;
    }

    public final Object a(Class cls) {
        boolean z;
        if (c == this) {
            z = true;
        } else {
            z = false;
        }
        hze.j("MlKitContext has been deleted", z);
        hze.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
