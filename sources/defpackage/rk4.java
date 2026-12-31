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
public final class rk4 {
    public static final Object k = new Object();
    public static final cu l = new zoa(0);
    public final Context a;
    public final String b;
    public final gl4 c;
    public final er2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final w56 g;
    public final x19 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public rk4(Context context, String str, gl4 gl4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        z6i.f(str);
        this.b = str;
        this.c = gl4Var;
        kc0 kc0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList f = new e17(context, new jt2(ComponentDiscoveryService.class, (byte) 26), (byte) 21).f();
        Trace.endSection();
        Trace.beginSection("Runtime");
        kff kffVar = kff.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(f);
        arrayList.add(new zq2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new zq2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(mq2.c(context, Context.class, new Class[0]));
        arrayList2.add(mq2.c(this, rk4.class, new Class[0]));
        arrayList2.add(mq2.c(gl4Var, gl4.class, new Class[0]));
        ojh ojhVar = new ojh((byte) 16);
        if ((Build.VERSION.SDK_INT >= 24 ? ej0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(mq2.c(kc0Var, kc0.class, new Class[0]));
        }
        er2 er2Var = new er2(kffVar, arrayList, arrayList2, ojhVar);
        this.d = er2Var;
        Trace.endSection();
        this.g = new w56(new dr2(this, context, (byte) 2));
        this.h = er2Var.d(jc3.class);
        ok4 ok4Var = new ok4(this);
        a();
        if (atomicBoolean.get()) {
            if0.e.a.get();
        }
        copyOnWriteArrayList.add(ok4Var);
        Trace.endSection();
    }

    public static rk4 c() {
        rk4 rk4Var;
        synchronized (k) {
            rk4Var = (rk4) l.get("[DEFAULT]");
            if (rk4Var != null) {
                ((jc3) rk4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + up.k() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return rk4Var;
    }

    public static rk4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            gl4 a = gl4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static rk4 g(Context context, gl4 gl4Var) {
        rk4 rk4Var;
        AtomicReference atomicReference = pk4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = pk4.a;
            if (atomicReference2.get() == null) {
                ?? obj = new Object();
                while (true) {
                    if (atomicReference2.compareAndSet(null, obj)) {
                        if0.b(application);
                        if0.e.a(obj);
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
            cu cuVar = l;
            z6i.j("FirebaseApp name [DEFAULT] already exists!", !cuVar.containsKey("[DEFAULT]"));
            z6i.i(context, "Application context cannot be null.");
            rk4Var = new rk4(context, "[DEFAULT]", gl4Var);
            cuVar.put("[DEFAULT]", rk4Var);
        }
        rk4Var.e();
        return rk4Var;
    }

    public final void a() {
        z6i.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.b(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(u2h.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(u2h.b(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i >= 24) {
            z = ej0.k(context);
        } else {
            z = true;
        }
        String str = this.b;
        if (!z) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            AtomicReference atomicReference = qk4.b;
            if (atomicReference.get() == null) {
                qk4 qk4Var = new qk4(context);
                while (!atomicReference.compareAndSet(null, qk4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(qk4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb2.append(str);
        Log.i("FirebaseApp", sb2.toString());
        a();
        this.d.k("[DEFAULT]".equals(str));
        ((jc3) this.h.get()).c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rk4)) {
            return false;
        }
        rk4 rk4Var = (rk4) obj;
        rk4Var.a();
        return this.b.equals(rk4Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        c73 c73Var = (c73) this.g.get();
        synchronized (c73Var) {
            z = c73Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        nw3 nw3Var = new nw3((Object) this);
        nw3Var.j(this.b, "name");
        nw3Var.j(this.c, "options");
        return nw3Var.toString();
    }
}
