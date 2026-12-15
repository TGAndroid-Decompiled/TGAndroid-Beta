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
public final class jm4 {
    public static final Object k = new Object();
    public static final pt l = new ova(0);
    public final Context a;
    public final String b;
    public final ym4 c;
    public final it2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final a96 g;
    public final d69 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public jm4(Context context, String str, ym4 ym4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        n7f.f(str);
        this.b = str;
        this.c = ym4Var;
        wb0 wb0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList A = new x37(context, new pv2(ComponentDiscoveryService.class), false, (byte) 15).A();
        Trace.endSection();
        Trace.beginSection("Runtime");
        uic uicVar = uic.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(A);
        arrayList.add(new dt2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new dt2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(qs2.c(context, Context.class, new Class[0]));
        arrayList2.add(qs2.c(this, jm4.class, new Class[0]));
        arrayList2.add(qs2.c(ym4Var, ym4.class, new Class[0]));
        ilf ilfVar = new ilf((byte) 15);
        if ((Build.VERSION.SDK_INT >= 24 ? ui0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(qs2.c(wb0Var, wb0.class, new Class[0]));
        }
        it2 it2Var = new it2(uicVar, arrayList, arrayList2, ilfVar);
        this.d = it2Var;
        Trace.endSection();
        this.g = new a96(new ht2(this, context, (byte) 2));
        this.h = it2Var.e(de3.class);
        gm4 gm4Var = new gm4(this);
        a();
        if (atomicBoolean.get()) {
            ze0.e.a.get();
        }
        copyOnWriteArrayList.add(gm4Var);
        Trace.endSection();
    }

    public static jm4 c() {
        jm4 jm4Var;
        synchronized (k) {
            jm4Var = (jm4) l.get("[DEFAULT]");
            if (jm4Var != null) {
                ((de3) jm4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + gp.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return jm4Var;
    }

    public static jm4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            ym4 a = ym4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static jm4 g(Context context, ym4 ym4Var) {
        jm4 jm4Var;
        AtomicReference atomicReference = hm4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = hm4.a;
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
            n7f.j("FirebaseApp name [DEFAULT] already exists!", !ptVar.containsKey("[DEFAULT]"));
            n7f.i(context, "Application context cannot be null.");
            jm4Var = new jm4(context, "[DEFAULT]", ym4Var);
            ptVar.put("[DEFAULT]", jm4Var);
        }
        jm4Var.e();
        return jm4Var;
    }

    public final void a() {
        n7f.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.a(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(w3e.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(w3e.b(this.c.b.getBytes(Charset.defaultCharset())));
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
            AtomicReference atomicReference = im4.b;
            if (atomicReference.get() == null) {
                im4 im4Var = new im4(context);
                while (!atomicReference.compareAndSet(null, im4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(im4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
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
        if (!(obj instanceof jm4)) {
            return false;
        }
        jm4 jm4Var = (jm4) obj;
        jm4Var.a();
        return this.b.equals(jm4Var.b);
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
        yt4 yt4Var = new yt4(this);
        yt4Var.e(this.b, "name");
        yt4Var.e(this.c, "options");
        return yt4Var.toString();
    }
}
