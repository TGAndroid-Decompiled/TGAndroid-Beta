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
public final class dm4 {
    public static final Object k = new Object();
    public static final pt l = new nxa(0);
    public final Context a;
    public final String b;
    public final sm4 c;
    public final gt2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final m96 g;
    public final x79 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public dm4(Context context, String str, sm4 sm4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        saf.f(str);
        this.b = str;
        this.c = sm4Var;
        wb0 wb0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList E = new vj2(context, new cq6(ComponentDiscoveryService.class, (byte) 18), (byte) 17).E();
        Trace.endSection();
        Trace.beginSection("Runtime");
        ilc ilcVar = ilc.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(E);
        arrayList.add(new bt2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new bt2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(os2.c(context, Context.class, new Class[0]));
        arrayList2.add(os2.c(this, dm4.class, new Class[0]));
        arrayList2.add(os2.c(sm4Var, sm4.class, new Class[0]));
        rof rofVar = new rof((byte) 15);
        if ((Build.VERSION.SDK_INT >= 24 ? ui0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(os2.c(wb0Var, wb0.class, new Class[0]));
        }
        gt2 gt2Var = new gt2(ilcVar, arrayList, arrayList2, rofVar);
        this.d = gt2Var;
        Trace.endSection();
        this.g = new m96(new ft2(this, context, (byte) 2));
        this.h = gt2Var.d(xd3.class);
        am4 am4Var = new am4(this);
        a();
        if (atomicBoolean.get()) {
            ze0.e.a.get();
        }
        copyOnWriteArrayList.add(am4Var);
        Trace.endSection();
    }

    public static dm4 c() {
        dm4 dm4Var;
        synchronized (k) {
            dm4Var = (dm4) l.get("[DEFAULT]");
            if (dm4Var != null) {
                ((xd3) dm4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + gp.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return dm4Var;
    }

    public static dm4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            sm4 a = sm4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static dm4 g(Context context, sm4 sm4Var) {
        dm4 dm4Var;
        AtomicReference atomicReference = bm4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = bm4.a;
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
            saf.j("FirebaseApp name [DEFAULT] already exists!", !ptVar.containsKey("[DEFAULT]"));
            saf.i(context, "Application context cannot be null.");
            dm4Var = new dm4(context, "[DEFAULT]", sm4Var);
            ptVar.put("[DEFAULT]", dm4Var);
        }
        dm4Var.e();
        return dm4Var;
    }

    public final void a() {
        saf.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.b(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(e7e.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(e7e.b(this.c.b.getBytes(Charset.defaultCharset())));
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
            AtomicReference atomicReference = cm4.b;
            if (atomicReference.get() == null) {
                cm4 cm4Var = new cm4(context);
                while (!atomicReference.compareAndSet(null, cm4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(cm4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb2.append(str);
        Log.i("FirebaseApp", sb2.toString());
        a();
        this.d.m("[DEFAULT]".equals(str));
        ((xd3) this.h.get()).c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dm4)) {
            return false;
        }
        dm4 dm4Var = (dm4) obj;
        dm4Var.a();
        return this.b.equals(dm4Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        g93 g93Var = (g93) this.g.get();
        synchronized (g93Var) {
            z = g93Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        xq4 xq4Var = new xq4(this);
        xq4Var.l(this.b, "name");
        xq4Var.l(this.c, "options");
        return xq4Var.toString();
    }
}
