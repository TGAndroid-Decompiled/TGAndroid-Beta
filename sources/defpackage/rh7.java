package defpackage;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
public final class rh7 {
    public static final Object b = new Object();
    public static rh7 c;
    public gr2 a;

    public static rh7 c() {
        boolean z;
        rh7 rh7Var;
        synchronized (b) {
            if (c != null) {
                z = true;
            } else {
                z = false;
            }
            vye.j("MlKitContext has not been initialized", z);
            rh7Var = c;
            vye.h(rh7Var);
        }
        return rh7Var;
    }

    public static rh7 d(Context context, Executor executor) {
        boolean z;
        rh7 rh7Var;
        synchronized (b) {
            if (c == null) {
                z = true;
            } else {
                z = false;
            }
            vye.j("MlKitContext is already initialized", z);
            ?? obj = new Object();
            c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList q = new th2(context, new wj6(MlKitComponentDiscoveryService.class, (byte) 20), (byte) 17).q();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            h22 h22Var = dr2.q;
            arrayList.addAll(q);
            arrayList2.add(oq2.c(context, Context.class, new Class[0]));
            arrayList2.add(oq2.c(obj, rh7.class, new Class[0]));
            gr2 gr2Var = new gr2(executor, arrayList, arrayList2, h22Var);
            obj.a = gr2Var;
            gr2Var.o(true);
            rh7Var = c;
        }
        return rh7Var;
    }

    public final Object a(Class cls) {
        boolean z;
        if (c == this) {
            z = true;
        } else {
            z = false;
        }
        vye.j("MlKitContext has been deleted", z);
        vye.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
