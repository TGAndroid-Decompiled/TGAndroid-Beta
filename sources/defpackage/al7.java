package defpackage;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
public final class al7 {
    public static final Object b = new Object();
    public static al7 c;
    public os2 a;

    public static al7 c() {
        boolean z;
        al7 al7Var;
        synchronized (b) {
            if (c != null) {
                z = true;
            } else {
                z = false;
            }
            n4f.j("MlKitContext has not been initialized", z);
            al7Var = c;
            n4f.h(al7Var);
        }
        return al7Var;
    }

    public static al7 d(Context context, Executor executor) {
        boolean z;
        al7 al7Var;
        synchronized (b) {
            if (c == null) {
                z = true;
            } else {
                z = false;
            }
            n4f.j("MlKitContext is already initialized", z);
            ?? obj = new Object();
            c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList F = new y17(context, new qt9(MlKitComponentDiscoveryService.class, (byte) 22), false, (byte) 16).F();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            k32 k32Var = ls2.q;
            arrayList.addAll(F);
            arrayList2.add(wr2.c(context, Context.class, new Class[0]));
            arrayList2.add(wr2.c(obj, al7.class, new Class[0]));
            os2 os2Var = new os2(executor, arrayList, arrayList2, k32Var);
            obj.a = os2Var;
            os2Var.n(true);
            al7Var = c;
        }
        return al7Var;
    }

    public final Object a(Class cls) {
        boolean z;
        if (c == this) {
            z = true;
        } else {
            z = false;
        }
        n4f.j("MlKitContext has been deleted", z);
        n4f.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
