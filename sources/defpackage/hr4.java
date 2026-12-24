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
public final class hr4 {
    public static final Object k = new Object();
    public static final ru l = new f5b(0);
    public final Context a;
    public final String b;
    public final wr4 c;
    public final qv2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final nf6 g;
    public final ne9 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public hr4(Context context, String str, wr4 wr4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        zkf.f(str);
        this.b = str;
        this.c = wr4Var;
        hd0 hd0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList m = new ab7(context, new ew6(ComponentDiscoveryService.class), (byte) 16).m();
        Trace.endSection();
        Trace.beginSection("Runtime");
        rtc rtcVar = rtc.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(m);
        arrayList.add(new lv2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new lv2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(yu2.c(context, Context.class, new Class[0]));
        arrayList2.add(yu2.c(this, hr4.class, new Class[0]));
        arrayList2.add(yu2.c(wr4Var, wr4.class, new Class[0]));
        ?? obj = new Object();
        if ((Build.VERSION.SDK_INT >= 24 ? gk0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(yu2.c(hd0Var, hd0.class, new Class[0]));
        }
        qv2 qv2Var = new qv2(rtcVar, arrayList, arrayList2, obj);
        this.d = qv2Var;
        Trace.endSection();
        this.g = new nf6(new pv2(this, context, (byte) 2));
        this.h = qv2Var.c(ch3.class);
        er4 er4Var = new er4(this);
        a();
        if (atomicBoolean.get()) {
            kg0.e.a.get();
        }
        copyOnWriteArrayList.add(er4Var);
        Trace.endSection();
    }

    public static hr4 c() {
        hr4 hr4Var;
        synchronized (k) {
            hr4Var = (hr4) l.get("[DEFAULT]");
            if (hr4Var != null) {
                ((ch3) hr4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + hq.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return hr4Var;
    }

    public static hr4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            wr4 a = wr4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static hr4 g(Context context, wr4 wr4Var) {
        hr4 hr4Var;
        AtomicReference atomicReference = fr4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = fr4.a;
            if (atomicReference2.get() == null) {
                ?? obj = new Object();
                while (true) {
                    if (atomicReference2.compareAndSet(null, obj)) {
                        kg0.b(application);
                        kg0.e.a(obj);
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
            ru ruVar = l;
            zkf.j("FirebaseApp name [DEFAULT] already exists!", !ruVar.containsKey("[DEFAULT]"));
            zkf.i(context, "Application context cannot be null.");
            hr4Var = new hr4(context, "[DEFAULT]", wr4Var);
            ruVar.put("[DEFAULT]", hr4Var);
        }
        hr4Var.e();
        return hr4Var;
    }

    public final void a() {
        zkf.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.a(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(ehe.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(ehe.b(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i >= 24) {
            z = gk0.k(context);
        } else {
            z = true;
        }
        String str = this.b;
        if (!z) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            AtomicReference atomicReference = gr4.b;
            if (atomicReference.get() == null) {
                gr4 gr4Var = new gr4(context);
                while (!atomicReference.compareAndSet(null, gr4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(gr4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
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
        ((ch3) this.h.get()).c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hr4)) {
            return false;
        }
        hr4 hr4Var = (hr4) obj;
        hr4Var.a();
        return this.b.equals(hr4Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        vb3 vb3Var = (vb3) this.g.get();
        synchronized (vb3Var) {
            z = vb3Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        ct4 ct4Var = new ct4(this);
        ct4Var.b(this.b, "name");
        ct4Var.b(this.c, "options");
        return ct4Var.toString();
    }
}
