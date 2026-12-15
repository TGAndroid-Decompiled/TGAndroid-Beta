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
public final class gm4 {
    public static final Object k = new Object();
    public static final pt l = new iva(0);
    public final Context a;
    public final String b;
    public final vm4 c;
    public final it2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final v86 g;
    public final x59 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public gm4(Context context, String str, vm4 vm4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        z6f.f(str);
        this.b = str;
        this.c = vm4Var;
        wb0 wb0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList A = new r37(context, new pv2(ComponentDiscoveryService.class), false, (byte) 15).A();
        Trace.endSection();
        Trace.beginSection("Runtime");
        jic jicVar = jic.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(A);
        arrayList.add(new dt2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new dt2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(qs2.c(context, Context.class, new Class[0]));
        arrayList2.add(qs2.c(this, gm4.class, new Class[0]));
        arrayList2.add(qs2.c(vm4Var, vm4.class, new Class[0]));
        ukf ukfVar = new ukf((byte) 15);
        if ((Build.VERSION.SDK_INT >= 24 ? ui0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(qs2.c(wb0Var, wb0.class, new Class[0]));
        }
        it2 it2Var = new it2(jicVar, arrayList, arrayList2, ukfVar);
        this.d = it2Var;
        Trace.endSection();
        this.g = new v86(new ht2(this, context, (byte) 2));
        this.h = it2Var.e(de3.class);
        dm4 dm4Var = new dm4(this);
        a();
        if (atomicBoolean.get()) {
            ze0.e.a.get();
        }
        copyOnWriteArrayList.add(dm4Var);
        Trace.endSection();
    }

    public static gm4 c() {
        gm4 gm4Var;
        synchronized (k) {
            gm4Var = (gm4) l.get("[DEFAULT]");
            if (gm4Var != null) {
                ((de3) gm4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + gp.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return gm4Var;
    }

    public static gm4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            vm4 a = vm4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static gm4 g(Context context, vm4 vm4Var) {
        gm4 gm4Var;
        AtomicReference atomicReference = em4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = em4.a;
            if (atomicReference2.get() == null) {
                ?? obj = new Object();
                while (true) {
                    if (atomicReference2.compareAndSet(null, obj)) {
                        ze0.b(application);
                        ze0.e.a(obj);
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
            pt ptVar = l;
            z6f.j("FirebaseApp name [DEFAULT] already exists!", !ptVar.containsKey("[DEFAULT]"));
            z6f.i(context, "Application context cannot be null.");
            gm4Var = new gm4(context, "[DEFAULT]", vm4Var);
            ptVar.put("[DEFAULT]", gm4Var);
        }
        gm4Var.e();
        return gm4Var;
    }

    public final void a() {
        z6f.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.a(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(i3e.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(i3e.b(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i >= 24) {
            z = ui0.k(context);
        } else {
            z = true;
        }
        String str = this.b;
        if (!z) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            AtomicReference atomicReference = fm4.b;
            if (atomicReference.get() == null) {
                fm4 fm4Var = new fm4(context);
                while (!atomicReference.compareAndSet(null, fm4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(fm4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb2.append(str);
        Log.i("FirebaseApp", sb2.toString());
        a();
        this.d.n("[DEFAULT]".equals(str));
        ((de3) this.h.get()).c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gm4)) {
            return false;
        }
        gm4 gm4Var = (gm4) obj;
        gm4Var.a();
        return this.b.equals(gm4Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        l93 l93Var = (l93) this.g.get();
        synchronized (l93Var) {
            z = l93Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        vt4 vt4Var = new vt4(this);
        vt4Var.e(this.b, "name");
        vt4Var.e(this.c, "options");
        return vt4Var.toString();
    }
}
