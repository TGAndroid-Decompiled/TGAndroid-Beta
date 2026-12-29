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
public final class en4 {
    public static final Object k = new Object();
    public static final bu l = new qva(0);
    public final Context a;
    public final String b;
    public final tn4 c;
    public final us2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final h96 g;
    public final f79 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public en4(Context context, String str, tn4 tn4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        ryh.f(str);
        this.b = str;
        this.c = tn4Var;
        pc0 pc0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList H = new gj2(context, new kq6(ComponentDiscoveryService.class, (byte) 24), (byte) 20).H();
        Trace.endSection();
        Trace.beginSection("Runtime");
        f7f f7fVar = f7f.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(H);
        arrayList.add(new ps2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new ps2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(cs2.c(context, Context.class, new Class[0]));
        arrayList2.add(cs2.c(this, en4.class, new Class[0]));
        arrayList2.add(cs2.c(tn4Var, tn4.class, new Class[0]));
        ?? obj = new Object();
        if ((Build.VERSION.SDK_INT >= 24 ? kj0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(cs2.c(pc0Var, pc0.class, new Class[0]));
        }
        us2 us2Var = new us2(f7fVar, arrayList, arrayList2, obj);
        this.d = us2Var;
        Trace.endSection();
        this.g = new h96(new ts2(this, context, (byte) 2));
        this.h = us2Var.e(yd3.class);
        bn4 bn4Var = new bn4(this);
        a();
        if (atomicBoolean.get()) {
            of0.e.a.get();
        }
        copyOnWriteArrayList.add(bn4Var);
        Trace.endSection();
    }

    public static en4 c() {
        en4 en4Var;
        synchronized (k) {
            en4Var = (en4) l.get("[DEFAULT]");
            if (en4Var != null) {
                ((yd3) en4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + sp.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return en4Var;
    }

    public static en4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            tn4 a = tn4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static en4 g(Context context, tn4 tn4Var) {
        en4 en4Var;
        AtomicReference atomicReference = cn4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = cn4.a;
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
            ryh.j("FirebaseApp name [DEFAULT] already exists!", !buVar.containsKey("[DEFAULT]"));
            ryh.i(context, "Application context cannot be null.");
            en4Var = new en4(context, "[DEFAULT]", tn4Var);
            buVar.put("[DEFAULT]", en4Var);
        }
        en4Var.e();
        return en4Var;
    }

    public final void a() {
        ryh.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.b(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(xug.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(xug.b(this.c.b.getBytes(Charset.defaultCharset())));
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
            AtomicReference atomicReference = dn4.b;
            if (atomicReference.get() == null) {
                dn4 dn4Var = new dn4(context);
                while (!atomicReference.compareAndSet(null, dn4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(dn4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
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
        ((yd3) this.h.get()).c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof en4)) {
            return false;
        }
        en4 en4Var = (en4) obj;
        en4Var.a();
        return this.b.equals(en4Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        r83 r83Var = (r83) this.g.get();
        synchronized (r83Var) {
            z = r83Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        kf4 kf4Var = new kf4((Object) this);
        kf4Var.r(this.b, "name");
        kf4Var.r(this.c, "options");
        return kf4Var.toString();
    }
}
