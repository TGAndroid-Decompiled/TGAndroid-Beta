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
public final class im4 {
    public static final Object k = new Object();
    public static final pt l = new lva(0);
    public final Context a;
    public final String b;
    public final xm4 c;
    public final it2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final x86 g;
    public final a69 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public im4(Context context, String str, xm4 xm4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        j7f.f(str);
        this.b = str;
        this.c = xm4Var;
        wb0 wb0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList A = new u37(context, new pv2(ComponentDiscoveryService.class), false, (byte) 15).A();
        Trace.endSection();
        Trace.beginSection("Runtime");
        qic qicVar = qic.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(A);
        arrayList.add(new dt2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new dt2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(qs2.c(context, Context.class, new Class[0]));
        arrayList2.add(qs2.c(this, im4.class, new Class[0]));
        arrayList2.add(qs2.c(xm4Var, xm4.class, new Class[0]));
        elf elfVar = new elf((byte) 15);
        if ((Build.VERSION.SDK_INT >= 24 ? ui0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(qs2.c(wb0Var, wb0.class, new Class[0]));
        }
        it2 it2Var = new it2(qicVar, arrayList, arrayList2, elfVar);
        this.d = it2Var;
        Trace.endSection();
        this.g = new x86(new ht2(this, context, (byte) 2));
        this.h = it2Var.e(de3.class);
        fm4 fm4Var = new fm4(this);
        a();
        if (atomicBoolean.get()) {
            ze0.e.a.get();
        }
        copyOnWriteArrayList.add(fm4Var);
        Trace.endSection();
    }

    public static im4 c() {
        im4 im4Var;
        synchronized (k) {
            im4Var = (im4) l.get("[DEFAULT]");
            if (im4Var != null) {
                ((de3) im4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + gp.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return im4Var;
    }

    public static im4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            xm4 a = xm4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static im4 g(Context context, xm4 xm4Var) {
        im4 im4Var;
        AtomicReference atomicReference = gm4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = gm4.a;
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
            j7f.j("FirebaseApp name [DEFAULT] already exists!", !ptVar.containsKey("[DEFAULT]"));
            j7f.i(context, "Application context cannot be null.");
            im4Var = new im4(context, "[DEFAULT]", xm4Var);
            ptVar.put("[DEFAULT]", im4Var);
        }
        im4Var.e();
        return im4Var;
    }

    public final void a() {
        j7f.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.a(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(s3e.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(s3e.b(this.c.b.getBytes(Charset.defaultCharset())));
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
            AtomicReference atomicReference = hm4.b;
            if (atomicReference.get() == null) {
                hm4 hm4Var = new hm4(context);
                while (!atomicReference.compareAndSet(null, hm4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(hm4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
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
        if (!(obj instanceof im4)) {
            return false;
        }
        im4 im4Var = (im4) obj;
        im4Var.a();
        return this.b.equals(im4Var.b);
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
        xt4 xt4Var = new xt4(this);
        xt4Var.e(this.b, "name");
        xt4Var.e(this.c, "options");
        return xt4Var.toString();
    }
}
