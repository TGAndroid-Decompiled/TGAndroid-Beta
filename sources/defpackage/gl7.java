package defpackage;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
public final class gl7 {
    public static final Object b = new Object();
    public static gl7 c;
    public ss2 a;

    public static gl7 c() {
        boolean z;
        gl7 gl7Var;
        synchronized (b) {
            if (c != null) {
                z = true;
            } else {
                z = false;
            }
            r4f.j("MlKitContext has not been initialized", z);
            gl7Var = c;
            r4f.h(gl7Var);
        }
        return gl7Var;
    }

    public static gl7 d(Context context, Executor executor) {
        boolean z;
        gl7 gl7Var;
        synchronized (b) {
            if (c == null) {
                z = true;
            } else {
                z = false;
            }
            r4f.j("MlKitContext is already initialized", z);
            ?? obj = new Object();
            c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList z2 = new e27(context, new mhd(MlKitComponentDiscoveryService.class), false, (byte) 15).z();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            p32 p32Var = ps2.q;
            arrayList.addAll(z2);
            arrayList2.add(as2.c(context, Context.class, new Class[0]));
            arrayList2.add(as2.c(obj, gl7.class, new Class[0]));
            ss2 ss2Var = new ss2(executor, arrayList, arrayList2, p32Var);
            obj.a = ss2Var;
            ss2Var.l(true);
            gl7Var = c;
        }
        return gl7Var;
    }

    public final Object a(Class cls) {
        boolean z;
        if (c == this) {
            z = true;
        } else {
            z = false;
        }
        r4f.j("MlKitContext has been deleted", z);
        r4f.h(this.a);
        return this.a.b(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
