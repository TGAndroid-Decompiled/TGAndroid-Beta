package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
public final class gj4 {
    public static final Object k = new Object();
    public static final ps l = new goa(0);
    public final Context a;
    public final String b;
    public final vj4 c;
    public final gr2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final k36 g;
    public final bz8 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public gj4(Context context, String str, vj4 vj4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        vye.f(str);
        this.b = str;
        this.c = vj4Var;
        na0 na0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList q = new th2(context, new wj6(ComponentDiscoveryService.class, (byte) 20), (byte) 17).q();
        Trace.endSection();
        Trace.beginSection("Runtime");
        dbc dbcVar = dbc.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(q);
        arrayList.add(new br2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new br2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(oq2.c(context, Context.class, new Class[0]));
        arrayList2.add(oq2.c(this, gj4.class, new Class[0]));
        arrayList2.add(oq2.c(vj4Var, vj4.class, new Class[0]));
        cdf cdfVar = new cdf((byte) 15);
        if ((Build.VERSION.SDK_INT >= 24 ? lh0.j(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(oq2.c(na0Var, na0.class, new Class[0]));
        }
        gr2 gr2Var = new gr2(dbcVar, arrayList, arrayList2, cdfVar);
        this.d = gr2Var;
        Trace.endSection();
        this.g = new k36(new fr2(this, context, (byte) 2));
        this.h = gr2Var.d(qb3.class);
        dj4 dj4Var = new dj4(this);
        a();
        if (atomicBoolean.get()) {
            qd0.e.a.get();
        }
        copyOnWriteArrayList.add(dj4Var);
        Trace.endSection();
    }

    public static gj4 c() {
        gj4 gj4Var;
        synchronized (k) {
            gj4Var = (gj4) l.get("[DEFAULT]");
            if (gj4Var != null) {
                ((qb3) gj4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + fo.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return gj4Var;
    }

    public static gj4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            vj4 a = vj4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static gj4 g(Context context, vj4 vj4Var) {
        gj4 gj4Var;
        AtomicReference atomicReference = ej4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = ej4.a;
            if (atomicReference2.get() == null) {
                ?? obj = new Object();
                while (true) {
                    if (atomicReference2.compareAndSet(null, obj)) {
                        qd0.b(application);
                        qd0.e.a(obj);
                        break;
                    } else if (atomicReference2.get() != null) {
                        break;
                    }
                }
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (k) {
            ps psVar = l;
            vye.j("FirebaseApp name [DEFAULT] already exists!", !psVar.containsKey("[DEFAULT]"));
            vye.i(context, "Application context cannot be null.");
            gj4Var = new gj4(context, "[DEFAULT]", vj4Var);
            psVar.put("[DEFAULT]", gj4Var);
        }
        gj4Var.e();
        return gj4Var;
    }

    public final void a() {
        vye.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.a(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(ivd.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(ivd.b(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i >= 24) {
            z = lh0.j(context);
        } else {
            z = true;
        }
        String str = this.b;
        if (!z) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            AtomicReference atomicReference = fj4.b;
            if (atomicReference.get() == null) {
                fj4 fj4Var = new fj4(context);
                while (!atomicReference.compareAndSet(null, fj4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(fj4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb2.append(str);
        Log.i("FirebaseApp", sb2.toString());
        a();
        this.d.o("[DEFAULT]".equals(str));
        ((qb3) this.h.get()).c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gj4)) {
            return false;
        }
        gj4 gj4Var = (gj4) obj;
        gj4Var.a();
        return this.b.equals(gj4Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        z63 z63Var = (z63) this.g.get();
        synchronized (z63Var) {
            z = z63Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        rn4 rn4Var = new rn4(this);
        rn4Var.a(this.b, "name");
        rn4Var.a(this.c, "options");
        return rn4Var.toString();
    }
}
