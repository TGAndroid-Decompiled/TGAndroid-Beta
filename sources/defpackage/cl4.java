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
public final class cl4 {
    public static final Object k = new Object();
    public static final bt l = new lra(0);
    public final Context a;
    public final String b;
    public final rl4 c;
    public final ns2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final f66 g;
    public final f29 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public cl4(Context context, String str, rl4 rl4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        v2f.f(str);
        this.b = str;
        this.c = rl4Var;
        kb0 kb0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList C = new n17(context, new ls9(ComponentDiscoveryService.class, (byte) 22), false, (byte) 16).C();
        Trace.endSection();
        Trace.beginSection("Runtime");
        mec mecVar = mec.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(C);
        arrayList.add(new is2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new is2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(vr2.c(context, Context.class, new Class[0]));
        arrayList2.add(vr2.c(this, cl4.class, new Class[0]));
        arrayList2.add(vr2.c(rl4Var, rl4.class, new Class[0]));
        xgf xgfVar = new xgf((byte) 15);
        if ((Build.VERSION.SDK_INT >= 24 ? ii0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(vr2.c(kb0Var, kb0.class, new Class[0]));
        }
        ns2 ns2Var = new ns2(mecVar, arrayList, arrayList2, xgfVar);
        this.d = ns2Var;
        Trace.endSection();
        this.g = new f66(new ms2(this, context, (byte) 2));
        this.h = ns2Var.e(gd3.class);
        zk4 zk4Var = new zk4(this);
        a();
        if (atomicBoolean.get()) {
            ne0.e.a.get();
        }
        copyOnWriteArrayList.add(zk4Var);
        Trace.endSection();
    }

    public static cl4 c() {
        cl4 cl4Var;
        synchronized (k) {
            cl4Var = (cl4) l.get("[DEFAULT]");
            if (cl4Var != null) {
                ((gd3) cl4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + so.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return cl4Var;
    }

    public static cl4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            rl4 a = rl4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static cl4 g(Context context, rl4 rl4Var) {
        cl4 cl4Var;
        AtomicReference atomicReference = al4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = al4.a;
            if (atomicReference2.get() == null) {
                ?? obj = new Object();
                while (true) {
                    if (atomicReference2.compareAndSet(null, obj)) {
                        ne0.b(application);
                        ne0.e.a(obj);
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
            bt btVar = l;
            v2f.j("FirebaseApp name [DEFAULT] already exists!", !btVar.containsKey("[DEFAULT]"));
            v2f.i(context, "Application context cannot be null.");
            cl4Var = new cl4(context, "[DEFAULT]", rl4Var);
            btVar.put("[DEFAULT]", cl4Var);
        }
        cl4Var.e();
        return cl4Var;
    }

    public final void a() {
        v2f.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.b(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(lzd.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(lzd.b(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i >= 24) {
            z = ii0.k(context);
        } else {
            z = true;
        }
        String str = this.b;
        if (!z) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            AtomicReference atomicReference = bl4.b;
            if (atomicReference.get() == null) {
                bl4 bl4Var = new bl4(context);
                while (!atomicReference.compareAndSet(null, bl4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(bl4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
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
        ((gd3) this.h.get()).c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cl4)) {
            return false;
        }
        cl4 cl4Var = (cl4) obj;
        cl4Var.a();
        return this.b.equals(cl4Var.b);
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
        tp4 tp4Var = new tp4(this);
        tp4Var.a(this.b, "name");
        tp4Var.a(this.c, "options");
        return tp4Var.toString();
    }
}
