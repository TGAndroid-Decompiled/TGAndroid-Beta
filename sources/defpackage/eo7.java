package defpackage;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
public final class eo7 {
    public static final Object b = new Object();
    public static eo7 c;
    public gt2 a;

    public static eo7 c() {
        boolean z;
        eo7 eo7Var;
        synchronized (b) {
            if (c != null) {
                z = true;
            } else {
                z = false;
            }
            raf.j("MlKitContext has not been initialized", z);
            eo7Var = c;
            raf.h(eo7Var);
        }
        return eo7Var;
    }

    public static eo7 d(Context context, Executor executor) {
        boolean z;
        eo7 eo7Var;
        synchronized (b) {
            if (c == null) {
                z = true;
            } else {
                z = false;
            }
            raf.j("MlKitContext is already initialized", z);
            ?? obj = new Object();
            c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList E = new vj2(context, new cq6(MlKitComponentDiscoveryService.class, (byte) 18), (byte) 17).E();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            i32 i32Var = dt2.q;
            arrayList.addAll(E);
            arrayList2.add(os2.c(context, Context.class, new Class[0]));
            arrayList2.add(os2.c(obj, eo7.class, new Class[0]));
            gt2 gt2Var = new gt2(executor, arrayList, arrayList2, i32Var);
            obj.a = gt2Var;
            gt2Var.m(true);
            eo7Var = c;
        }
        return eo7Var;
    }

    public final Object a(Class cls) {
        boolean z;
        if (c == this) {
            z = true;
        } else {
            z = false;
        }
        raf.j("MlKitContext has been deleted", z);
        raf.h(this.a);
        return this.a.b(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
