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
public final class ik4 {
    public static final Object k = new Object();
    public static final os l = new uqa(0);
    public final Context a;
    public final String b;
    public final xk4 c;
    public final as2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final l56 g;
    public final n19 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public ik4(Context context, String str, xk4 xk4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        w1f.f(str);
        this.b = str;
        this.c = xk4Var;
        xa0 xa0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList G = new u07(context, new tr9(ComponentDiscoveryService.class, (byte) 23), false, (byte) 16).G();
        Trace.endSection();
        Trace.beginSection("Runtime");
        pdc pdcVar = pdc.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(G);
        arrayList.add(new vr2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new vr2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(ir2.c(context, Context.class, new Class[0]));
        arrayList2.add(ir2.c(this, ik4.class, new Class[0]));
        arrayList2.add(ir2.c(xk4Var, xk4.class, new Class[0]));
        wff wffVar = new wff((byte) 15);
        if ((Build.VERSION.SDK_INT >= 24 ? vh0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(ir2.c(xa0Var, xa0.class, new Class[0]));
        }
        as2 as2Var = new as2(pdcVar, arrayList, arrayList2, wffVar);
        this.d = as2Var;
        Trace.endSection();
        this.g = new l56(new zr2(this, context, (byte) 2));
        this.h = as2Var.c(nc3.class);
        fk4 fk4Var = new fk4(this);
        a();
        if (atomicBoolean.get()) {
            ae0.e.a.get();
        }
        copyOnWriteArrayList.add(fk4Var);
        Trace.endSection();
    }

    public static ik4 c() {
        ik4 ik4Var;
        synchronized (k) {
            ik4Var = (ik4) l.get("[DEFAULT]");
            if (ik4Var != null) {
                ((nc3) ik4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + fo.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return ik4Var;
    }

    public static ik4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            xk4 a = xk4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static ik4 g(Context context, xk4 xk4Var) {
        ik4 ik4Var;
        AtomicReference atomicReference = gk4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = gk4.a;
            if (atomicReference2.get() == null) {
                ?? obj = new Object();
                while (true) {
                    if (atomicReference2.compareAndSet(null, obj)) {
                        ae0.b(application);
                        ae0.e.a(obj);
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
            os osVar = l;
            w1f.j("FirebaseApp name [DEFAULT] already exists!", !osVar.containsKey("[DEFAULT]"));
            w1f.i(context, "Application context cannot be null.");
            ik4Var = new ik4(context, "[DEFAULT]", xk4Var);
            osVar.put("[DEFAULT]", ik4Var);
        }
        ik4Var.e();
        return ik4Var;
    }

    public final void a() {
        w1f.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.a(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(kyd.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(kyd.b(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i >= 24) {
            z = vh0.k(context);
        } else {
            z = true;
        }
        String str = this.b;
        if (!z) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            AtomicReference atomicReference = hk4.b;
            if (atomicReference.get() == null) {
                hk4 hk4Var = new hk4(context);
                while (!atomicReference.compareAndSet(null, hk4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(hk4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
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
        ((nc3) this.h.get()).c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ik4)) {
            return false;
        }
        ik4 ik4Var = (ik4) obj;
        ik4Var.a();
        return this.b.equals(ik4Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        w73 w73Var = (w73) this.g.get();
        synchronized (w73Var) {
            z = w73Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        ap4 ap4Var = new ap4(this);
        ap4Var.a(this.b, "name");
        ap4Var.a(this.c, "options");
        return ap4Var.toString();
    }
}
