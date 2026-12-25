package defpackage;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
public final class rt7 {
    public static final Object b = new Object();
    public static rt7 c;
    public ov2 a;

    public static rt7 c() {
        boolean z;
        rt7 rt7Var;
        synchronized (b) {
            if (c != null) {
                z = true;
            } else {
                z = false;
            }
            rjf.j("MlKitContext has not been initialized", z);
            rt7Var = c;
            rjf.h(rt7Var);
        }
        return rt7Var;
    }

    public static rt7 d(Context context, Executor executor) {
        boolean z;
        rt7 rt7Var;
        synchronized (b) {
            if (c == null) {
                z = true;
            } else {
                z = false;
            }
            rjf.j("MlKitContext is already initialized", z);
            ?? obj = new Object();
            c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList m = new la7(context, new bw6(MlKitComponentDiscoveryService.class), (byte) 16).m();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            es2 es2Var = lv2.q;
            arrayList.addAll(m);
            arrayList2.add(wu2.c(context, Context.class, new Class[0]));
            arrayList2.add(wu2.c(obj, rt7.class, new Class[0]));
            ov2 ov2Var = new ov2(executor, arrayList, arrayList2, es2Var);
            obj.a = ov2Var;
            ov2Var.m(true);
            rt7Var = c;
        }
        return rt7Var;
    }

    public final Object a(Class cls) {
        boolean z;
        if (c == this) {
            z = true;
        } else {
            z = false;
        }
        rjf.j("MlKitContext has been deleted", z);
        rjf.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
