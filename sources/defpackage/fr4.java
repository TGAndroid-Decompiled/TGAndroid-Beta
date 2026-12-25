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
public final class fr4 {
    public static final Object k = new Object();
    public static final ru l = new f4b(0);
    public final Context a;
    public final String b;
    public final ur4 c;
    public final ov2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final kf6 g;
    public final od9 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public fr4(Context context, String str, ur4 ur4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        rjf.f(str);
        this.b = str;
        this.c = ur4Var;
        hd0 hd0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList m = new la7(context, new bw6(ComponentDiscoveryService.class), (byte) 16).m();
        Trace.endSection();
        Trace.beginSection("Runtime");
        isc iscVar = isc.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(m);
        arrayList.add(new jv2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new jv2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(wu2.c(context, Context.class, new Class[0]));
        arrayList2.add(wu2.c(this, fr4.class, new Class[0]));
        arrayList2.add(wu2.c(ur4Var, ur4.class, new Class[0]));
        ?? obj = new Object();
        if ((Build.VERSION.SDK_INT >= 24 ? gk0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(wu2.c(hd0Var, hd0.class, new Class[0]));
        }
        ov2 ov2Var = new ov2(iscVar, arrayList, arrayList2, obj);
        this.d = ov2Var;
        Trace.endSection();
        this.g = new kf6(new nv2(this, context, (byte) 2));
        this.h = ov2Var.c(ah3.class);
        cr4 cr4Var = new cr4(this);
        a();
        if (atomicBoolean.get()) {
            kg0.e.a.get();
        }
        copyOnWriteArrayList.add(cr4Var);
        Trace.endSection();
    }

    public static fr4 c() {
        fr4 fr4Var;
        synchronized (k) {
            fr4Var = (fr4) l.get("[DEFAULT]");
            if (fr4Var != null) {
                ((ah3) fr4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + hq.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return fr4Var;
    }

    public static fr4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            ur4 a = ur4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static fr4 g(Context context, ur4 ur4Var) {
        fr4 fr4Var;
        AtomicReference atomicReference = dr4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = dr4.a;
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
            rjf.j("FirebaseApp name [DEFAULT] already exists!", !ruVar.containsKey("[DEFAULT]"));
            rjf.i(context, "Application context cannot be null.");
            fr4Var = new fr4(context, "[DEFAULT]", ur4Var);
            ruVar.put("[DEFAULT]", fr4Var);
        }
        fr4Var.e();
        return fr4Var;
    }

    public final void a() {
        rjf.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.a(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(zfe.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(zfe.b(this.c.b.getBytes(Charset.defaultCharset())));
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
            AtomicReference atomicReference = er4.b;
            if (atomicReference.get() == null) {
                er4 er4Var = new er4(context);
                while (!atomicReference.compareAndSet(null, er4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(er4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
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
        ((ah3) this.h.get()).c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fr4)) {
            return false;
        }
        fr4 fr4Var = (fr4) obj;
        fr4Var.a();
        return this.b.equals(fr4Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        tb3 tb3Var = (tb3) this.g.get();
        synchronized (tb3Var) {
            z = tb3Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        at4 at4Var = new at4(this);
        at4Var.b(this.b, "name");
        at4Var.b(this.c, "options");
        return at4Var.toString();
    }
}
