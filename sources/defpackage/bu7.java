package defpackage;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
public final class bu7 {
    public static final Object b = new Object();
    public static bu7 c;
    public iv2 a;

    public static bu7 c() {
        boolean z;
        bu7 bu7Var;
        synchronized (b) {
            if (c != null) {
                z = true;
            } else {
                z = false;
            }
            g4h.j("MlKitContext has not been initialized", z);
            bu7Var = c;
            g4h.h(bu7Var);
        }
        return bu7Var;
    }

    public static bu7 d(Context context, Executor executor) {
        boolean z;
        bu7 bu7Var;
        synchronized (b) {
            if (c == null) {
                z = true;
            } else {
                z = false;
            }
            g4h.j("MlKitContext is already initialized", z);
            ?? obj = new Object();
            c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList h = new sa7(context, new mgf(MlKitComponentDiscoveryService.class, (byte) 23), (byte) 16).h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            yr2 yr2Var = fv2.q;
            arrayList.addAll(h);
            arrayList2.add(qu2.c(context, Context.class, new Class[0]));
            arrayList2.add(qu2.c(obj, bu7.class, new Class[0]));
            iv2 iv2Var = new iv2(executor, arrayList, arrayList2, yr2Var);
            obj.a = iv2Var;
            iv2Var.l(true);
            bu7Var = c;
        }
        return bu7Var;
    }

    public final Object a(Class cls) {
        boolean z;
        if (c == this) {
            z = true;
        } else {
            z = false;
        }
        g4h.j("MlKitContext has been deleted", z);
        g4h.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
