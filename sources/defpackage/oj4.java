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
public final class oj4 {
    public static final Object k = new Object();
    public static final qt l = new poa(0);
    public final Context a;
    public final String b;
    public final dk4 c;
    public final ds2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final f46 g;
    public final kz8 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public oj4(Context context, String str, dk4 dk4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        hze.f(str);
        this.b = str;
        this.c = dk4Var;
        nb0 nb0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList p = new nz6(context, new rk6(ComponentDiscoveryService.class, (byte) 19), (byte) 16).p();
        Trace.endSection();
        Trace.beginSection("Runtime");
        obc obcVar = obc.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(p);
        arrayList.add(new yr2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new yr2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(lr2.c(context, Context.class, new Class[0]));
        arrayList2.add(lr2.c(this, oj4.class, new Class[0]));
        arrayList2.add(lr2.c(dk4Var, dk4.class, new Class[0]));
        odf odfVar = new odf((byte) 15);
        if ((Build.VERSION.SDK_INT >= 24 ? li0.j(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(lr2.c(nb0Var, nb0.class, new Class[0]));
        }
        ds2 ds2Var = new ds2(obcVar, arrayList, arrayList2, odfVar);
        this.d = ds2Var;
        Trace.endSection();
        this.g = new f46(new cs2(this, context, (byte) 2));
        this.h = ds2Var.d(pc3.class);
        lj4 lj4Var = new lj4(this);
        a();
        if (atomicBoolean.get()) {
            qe0.e.a.get();
        }
        copyOnWriteArrayList.add(lj4Var);
        Trace.endSection();
    }

    public static oj4 c() {
        oj4 oj4Var;
        synchronized (k) {
            oj4Var = (oj4) l.get("[DEFAULT]");
            if (oj4Var != null) {
                ((pc3) oj4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + gp.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return oj4Var;
    }

    public static oj4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            dk4 a = dk4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static oj4 g(Context context, dk4 dk4Var) {
        oj4 oj4Var;
        AtomicReference atomicReference = mj4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = mj4.a;
            if (atomicReference2.get() == null) {
                ?? obj = new Object();
                while (true) {
                    if (atomicReference2.compareAndSet(null, obj)) {
                        qe0.b(application);
                        qe0.e.a(obj);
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
            qt qtVar = l;
            hze.j("FirebaseApp name [DEFAULT] already exists!", !qtVar.containsKey("[DEFAULT]"));
            hze.i(context, "Application context cannot be null.");
            oj4Var = new oj4(context, "[DEFAULT]", dk4Var);
            qtVar.put("[DEFAULT]", oj4Var);
        }
        oj4Var.e();
        return oj4Var;
    }

    public final void a() {
        hze.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.a(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(awd.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(awd.b(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i >= 24) {
            z = li0.j(context);
        } else {
            z = true;
        }
        String str = this.b;
        if (!z) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            AtomicReference atomicReference = nj4.b;
            if (atomicReference.get() == null) {
                nj4 nj4Var = new nj4(context);
                while (!atomicReference.compareAndSet(null, nj4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(nj4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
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
        ((pc3) this.h.get()).c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof oj4)) {
            return false;
        }
        oj4 oj4Var = (oj4) obj;
        oj4Var.a();
        return this.b.equals(oj4Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        y73 y73Var = (y73) this.g.get();
        synchronized (y73Var) {
            z = y73Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        do4 do4Var = new do4(this);
        do4Var.a(this.b, "name");
        do4Var.a(this.c, "options");
        return do4Var.toString();
    }
}
