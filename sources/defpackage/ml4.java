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
public final class ml4 {
    public static final Object k = new Object();
    public static final ct l = new xsa(0);
    public final Context a;
    public final String b;
    public final bm4 c;
    public final os2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final p66 g;
    public final m39 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public ml4(Context context, String str, bm4 bm4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        n4f.f(str);
        this.b = str;
        this.c = bm4Var;
        lb0 lb0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList F = new y17(context, new qt9(ComponentDiscoveryService.class, (byte) 22), false, (byte) 16).F();
        Trace.endSection();
        Trace.beginSection("Runtime");
        bgc bgcVar = bgc.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(F);
        arrayList.add(new js2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new js2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(wr2.c(context, Context.class, new Class[0]));
        arrayList2.add(wr2.c(this, ml4.class, new Class[0]));
        arrayList2.add(wr2.c(bm4Var, bm4.class, new Class[0]));
        lif lifVar = new lif((byte) 15);
        if ((Build.VERSION.SDK_INT >= 24 ? ji0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(wr2.c(lb0Var, lb0.class, new Class[0]));
        }
        os2 os2Var = new os2(bgcVar, arrayList, arrayList2, lifVar);
        this.d = os2Var;
        Trace.endSection();
        this.g = new p66(new ns2(this, context, (byte) 2));
        this.h = os2Var.c(gd3.class);
        jl4 jl4Var = new jl4(this);
        a();
        if (atomicBoolean.get()) {
            oe0.e.a.get();
        }
        copyOnWriteArrayList.add(jl4Var);
        Trace.endSection();
    }

    public static ml4 c() {
        ml4 ml4Var;
        synchronized (k) {
            ml4Var = (ml4) l.get("[DEFAULT]");
            if (ml4Var != null) {
                ((gd3) ml4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + to.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return ml4Var;
    }

    public static ml4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            bm4 a = bm4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static ml4 g(Context context, bm4 bm4Var) {
        ml4 ml4Var;
        AtomicReference atomicReference = kl4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = kl4.a;
            if (atomicReference2.get() == null) {
                ?? obj = new Object();
                while (true) {
                    if (atomicReference2.compareAndSet(null, obj)) {
                        oe0.b(application);
                        oe0.e.a(obj);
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
            ct ctVar = l;
            n4f.j("FirebaseApp name [DEFAULT] already exists!", !ctVar.containsKey("[DEFAULT]"));
            n4f.i(context, "Application context cannot be null.");
            ml4Var = new ml4(context, "[DEFAULT]", bm4Var);
            ctVar.put("[DEFAULT]", ml4Var);
        }
        ml4Var.e();
        return ml4Var;
    }

    public final void a() {
        n4f.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.a(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(a1e.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(a1e.b(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i >= 24) {
            z = ji0.k(context);
        } else {
            z = true;
        }
        String str = this.b;
        if (!z) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            AtomicReference atomicReference = ll4.b;
            if (atomicReference.get() == null) {
                ll4 ll4Var = new ll4(context);
                while (!atomicReference.compareAndSet(null, ll4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(ll4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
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
        ((gd3) this.h.get()).c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ml4)) {
            return false;
        }
        ml4 ml4Var = (ml4) obj;
        ml4Var.a();
        return this.b.equals(ml4Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        p83 p83Var = (p83) this.g.get();
        synchronized (p83Var) {
            z = p83Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        cq4 cq4Var = new cq4(this);
        cq4Var.a(this.b, "name");
        cq4Var.a(this.c, "options");
        return cq4Var.toString();
    }
}
