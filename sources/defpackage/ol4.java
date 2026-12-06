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
public final class ol4 {
    public static final Object k = new Object();
    public static final ht l = new kta(0);
    public final Context a;
    public final String b;
    public final dm4 c;
    public final ss2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final u66 g;
    public final v39 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public ol4(Context context, String str, dm4 dm4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        r4f.f(str);
        this.b = str;
        this.c = dm4Var;
        qb0 qb0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList z = new e27(context, new mhd(ComponentDiscoveryService.class), false, (byte) 15).z();
        Trace.endSection();
        Trace.beginSection("Runtime");
        igc igcVar = igc.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(z);
        arrayList.add(new ns2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new ns2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(as2.c(context, Context.class, new Class[0]));
        arrayList2.add(as2.c(this, ol4.class, new Class[0]));
        arrayList2.add(as2.c(dm4Var, dm4.class, new Class[0]));
        rif rifVar = new rif((byte) 15);
        if ((Build.VERSION.SDK_INT >= 24 ? oi0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(as2.c(qb0Var, qb0.class, new Class[0]));
        }
        ss2 ss2Var = new ss2(igcVar, arrayList, arrayList2, rifVar);
        this.d = ss2Var;
        Trace.endSection();
        this.g = new u66(new rs2(this, context, (byte) 2));
        this.h = ss2Var.e(md3.class);
        ll4 ll4Var = new ll4(this);
        a();
        if (atomicBoolean.get()) {
            te0.e.a.get();
        }
        copyOnWriteArrayList.add(ll4Var);
        Trace.endSection();
    }

    public static ol4 c() {
        ol4 ol4Var;
        synchronized (k) {
            ol4Var = (ol4) l.get("[DEFAULT]");
            if (ol4Var != null) {
                ((md3) ol4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + yo.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return ol4Var;
    }

    public static ol4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            dm4 a = dm4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static ol4 g(Context context, dm4 dm4Var) {
        ol4 ol4Var;
        AtomicReference atomicReference = ml4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = ml4.a;
            if (atomicReference2.get() == null) {
                ?? obj = new Object();
                while (true) {
                    if (atomicReference2.compareAndSet(null, obj)) {
                        te0.b(application);
                        te0.e.a(obj);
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
            ht htVar = l;
            r4f.j("FirebaseApp name [DEFAULT] already exists!", !htVar.containsKey("[DEFAULT]"));
            r4f.i(context, "Application context cannot be null.");
            ol4Var = new ol4(context, "[DEFAULT]", dm4Var);
            htVar.put("[DEFAULT]", ol4Var);
        }
        ol4Var.e();
        return ol4Var;
    }

    public final void a() {
        r4f.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.b(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(e1e.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(e1e.b(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i >= 24) {
            z = oi0.k(context);
        } else {
            z = true;
        }
        String str = this.b;
        if (!z) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            AtomicReference atomicReference = nl4.b;
            if (atomicReference.get() == null) {
                nl4 nl4Var = new nl4(context);
                while (!atomicReference.compareAndSet(null, nl4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(nl4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb2.append(str);
        Log.i("FirebaseApp", sb2.toString());
        a();
        this.d.l("[DEFAULT]".equals(str));
        ((md3) this.h.get()).c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ol4)) {
            return false;
        }
        ol4 ol4Var = (ol4) obj;
        ol4Var.a();
        return this.b.equals(ol4Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        u83 u83Var = (u83) this.g.get();
        synchronized (u83Var) {
            z = u83Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        et4 et4Var = new et4(this);
        et4Var.d(this.b, "name");
        et4Var.d(this.c, "options");
        return et4Var.toString();
    }
}
