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
public final class bl4 {
    public static final Object k = new Object();
    public static final bt l = new kra(0);
    public final Context a;
    public final String b;
    public final ql4 c;
    public final ns2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final e66 g;
    public final e29 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public bl4(Context context, String str, ql4 ql4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        u2f.f(str);
        this.b = str;
        this.c = ql4Var;
        kb0 kb0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList C = new m17(context, new ks9(ComponentDiscoveryService.class, (byte) 22), false, (byte) 16).C();
        Trace.endSection();
        Trace.beginSection("Runtime");
        lec lecVar = lec.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(C);
        arrayList.add(new is2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new is2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(vr2.c(context, Context.class, new Class[0]));
        arrayList2.add(vr2.c(this, bl4.class, new Class[0]));
        arrayList2.add(vr2.c(ql4Var, ql4.class, new Class[0]));
        wgf wgfVar = new wgf((byte) 15);
        if ((Build.VERSION.SDK_INT >= 24 ? ii0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(vr2.c(kb0Var, kb0.class, new Class[0]));
        }
        ns2 ns2Var = new ns2(lecVar, arrayList, arrayList2, wgfVar);
        this.d = ns2Var;
        Trace.endSection();
        this.g = new e66(new ms2(this, context, (byte) 2));
        this.h = ns2Var.e(gd3.class);
        yk4 yk4Var = new yk4(this);
        a();
        if (atomicBoolean.get()) {
            ne0.e.a.get();
        }
        copyOnWriteArrayList.add(yk4Var);
        Trace.endSection();
    }

    public static bl4 c() {
        bl4 bl4Var;
        synchronized (k) {
            bl4Var = (bl4) l.get("[DEFAULT]");
            if (bl4Var != null) {
                ((gd3) bl4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + so.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return bl4Var;
    }

    public static bl4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            ql4 a = ql4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static bl4 g(Context context, ql4 ql4Var) {
        bl4 bl4Var;
        AtomicReference atomicReference = zk4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = zk4.a;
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
            u2f.j("FirebaseApp name [DEFAULT] already exists!", !btVar.containsKey("[DEFAULT]"));
            u2f.i(context, "Application context cannot be null.");
            bl4Var = new bl4(context, "[DEFAULT]", ql4Var);
            btVar.put("[DEFAULT]", bl4Var);
        }
        bl4Var.e();
        return bl4Var;
    }

    public final void a() {
        u2f.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.b(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(kzd.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(kzd.b(this.c.b.getBytes(Charset.defaultCharset())));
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
            AtomicReference atomicReference = al4.b;
            if (atomicReference.get() == null) {
                al4 al4Var = new al4(context);
                while (!atomicReference.compareAndSet(null, al4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(al4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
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
        if (!(obj instanceof bl4)) {
            return false;
        }
        bl4 bl4Var = (bl4) obj;
        bl4Var.a();
        return this.b.equals(bl4Var.b);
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
        sp4 sp4Var = new sp4(this);
        sp4Var.a(this.b, "name");
        sp4Var.a(this.c, "options");
        return sp4Var.toString();
    }
}
