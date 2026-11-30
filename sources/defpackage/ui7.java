package defpackage;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
public final class ui7 {
    public static final Object b = new Object();
    public static ui7 c;
    public hr2 a;

    public static ui7 c() {
        boolean z;
        ui7 ui7Var;
        synchronized (b) {
            if (c != null) {
                z = true;
            } else {
                z = false;
            }
            r0f.j("MlKitContext has not been initialized", z);
            ui7Var = c;
            r0f.h(ui7Var);
        }
        return ui7Var;
    }

    public static ui7 d(Context context, Executor executor) {
        boolean z;
        ui7 ui7Var;
        synchronized (b) {
            if (c == null) {
                z = true;
            } else {
                z = false;
            }
            r0f.j("MlKitContext is already initialized", z);
            ?? obj = new Object();
            c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList C = new uh2(context, new al6(MlKitComponentDiscoveryService.class, (byte) 19), (byte) 17).C();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            h22 h22Var = er2.q;
            arrayList.addAll(C);
            arrayList2.add(pq2.c(context, Context.class, new Class[0]));
            arrayList2.add(pq2.c(obj, ui7.class, new Class[0]));
            hr2 hr2Var = new hr2(executor, arrayList, arrayList2, h22Var);
            obj.a = hr2Var;
            hr2Var.n(true);
            ui7Var = c;
        }
        return ui7Var;
    }

    public final Object a(Class cls) {
        boolean z;
        if (c == this) {
            z = true;
        } else {
            z = false;
        }
        r0f.j("MlKitContext has been deleted", z);
        r0f.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
