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
public final class dn4 {
    public static final Object k = new Object();
    public static final bu l = new wta(0);
    public final Context a;
    public final String b;
    public final sn4 c;
    public final ts2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final d96 g;
    public final n59 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public dn4(Context context, String str, sn4 sn4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        dvh.f(str);
        this.b = str;
        this.c = sn4Var;
        pc0 pc0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList H = new fj2(context, new pp6(ComponentDiscoveryService.class, (byte) 24), (byte) 20).H();
        Trace.endSection();
        Trace.beginSection("Runtime");
        n3f n3fVar = n3f.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(H);
        arrayList.add(new os2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new os2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(bs2.c(context, Context.class, new Class[0]));
        arrayList2.add(bs2.c(this, dn4.class, new Class[0]));
        arrayList2.add(bs2.c(sn4Var, sn4.class, new Class[0]));
        ?? obj = new Object();
        if ((Build.VERSION.SDK_INT >= 24 ? kj0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(bs2.c(pc0Var, pc0.class, new Class[0]));
        }
        ts2 ts2Var = new ts2(n3fVar, arrayList, arrayList2, obj);
        this.d = ts2Var;
        Trace.endSection();
        this.g = new d96(new ss2(this, context, (byte) 2));
        this.h = ts2Var.e(xd3.class);
        an4 an4Var = new an4(this);
        a();
        if (atomicBoolean.get()) {
            of0.e.a.get();
        }
        copyOnWriteArrayList.add(an4Var);
        Trace.endSection();
    }

    public static dn4 c() {
        dn4 dn4Var;
        synchronized (k) {
            dn4Var = (dn4) l.get("[DEFAULT]");
            if (dn4Var != null) {
                ((xd3) dn4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + sp.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return dn4Var;
    }

    public static dn4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            sn4 a = sn4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static dn4 g(Context context, sn4 sn4Var) {
        dn4 dn4Var;
        AtomicReference atomicReference = bn4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = bn4.a;
            if (atomicReference2.get() == null) {
                ?? obj = new Object();
                while (true) {
                    if (atomicReference2.compareAndSet(null, obj)) {
                        of0.b(application);
                        of0.e.a(obj);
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
            bu buVar = l;
            dvh.j("FirebaseApp name [DEFAULT] already exists!", !buVar.containsKey("[DEFAULT]"));
            dvh.i(context, "Application context cannot be null.");
            dn4Var = new dn4(context, "[DEFAULT]", sn4Var);
            buVar.put("[DEFAULT]", dn4Var);
        }
        dn4Var.e();
        return dn4Var;
    }

    public final void a() {
        dvh.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.b(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(grg.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(grg.b(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i >= 24) {
            z = kj0.k(context);
        } else {
            z = true;
        }
        String str = this.b;
        if (!z) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            AtomicReference atomicReference = cn4.b;
            if (atomicReference.get() == null) {
                cn4 cn4Var = new cn4(context);
                while (!atomicReference.compareAndSet(null, cn4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(cn4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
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
        ((xd3) this.h.get()).c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dn4)) {
            return false;
        }
        dn4 dn4Var = (dn4) obj;
        dn4Var.a();
        return this.b.equals(dn4Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        q83 q83Var = (q83) this.g.get();
        synchronized (q83Var) {
            z = q83Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        jf4 jf4Var = new jf4((Object) this);
        jf4Var.r(this.b, "name");
        jf4Var.r(this.c, "options");
        return jf4Var.toString();
    }
}
