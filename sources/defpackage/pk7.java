package defpackage;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
public final class pk7 {
    public static final Object b = new Object();
    public static pk7 c;
    public os2 a;

    public static pk7 c() {
        boolean z;
        pk7 pk7Var;
        synchronized (b) {
            if (c != null) {
                z = true;
            } else {
                z = false;
            }
            u2f.j("MlKitContext has not been initialized", z);
            pk7Var = c;
            u2f.h(pk7Var);
        }
        return pk7Var;
    }

    public static pk7 d(Context context, Executor executor) {
        boolean z;
        pk7 pk7Var;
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
            ArrayList C = new o17(context, new ls9(MlKitComponentDiscoveryService.class, (byte) 22), false, (byte) 16).C();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            l32 l32Var = ls2.q;
            arrayList.addAll(C);
            arrayList2.add(wr2.c(context, Context.class, new Class[0]));
            arrayList2.add(wr2.c(obj, pk7.class, new Class[0]));
            os2 os2Var = new os2(executor, arrayList, arrayList2, l32Var);
            obj.a = os2Var;
            os2Var.l(true);
            pk7Var = c;
        }
        return pk7Var;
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
