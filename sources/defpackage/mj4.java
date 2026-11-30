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
public final class mj4 {
    public static final Object k = new Object();
    public static final ps l = new npa(0);
    public final Context a;
    public final String b;
    public final bk4 c;
    public final hr2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final n46 g;
    public final k09 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public mj4(Context context, String str, bk4 bk4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        r0f.f(str);
        this.b = str;
        this.c = bk4Var;
        na0 na0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList C = new uh2(context, new al6(ComponentDiscoveryService.class, (byte) 19), (byte) 17).C();
        Trace.endSection();
        Trace.beginSection("Runtime");
        kcc kccVar = kcc.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(C);
        arrayList.add(new cr2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new cr2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(pq2.c(context, Context.class, new Class[0]));
        arrayList2.add(pq2.c(this, mj4.class, new Class[0]));
        arrayList2.add(pq2.c(bk4Var, bk4.class, new Class[0]));
        uef uefVar = new uef((byte) 15);
        if ((Build.VERSION.SDK_INT >= 24 ? lh0.j(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(pq2.c(na0Var, na0.class, new Class[0]));
        }
        hr2 hr2Var = new hr2(kccVar, arrayList, arrayList2, uefVar);
        this.d = hr2Var;
        Trace.endSection();
        this.g = new n46(new gr2(this, context, (byte) 2));
        this.h = hr2Var.d(tb3.class);
        jj4 jj4Var = new jj4(this);
        a();
        if (atomicBoolean.get()) {
            qd0.e.a.get();
        }
        copyOnWriteArrayList.add(jj4Var);
        Trace.endSection();
    }

    public static mj4 c() {
        mj4 mj4Var;
        synchronized (k) {
            mj4Var = (mj4) l.get("[DEFAULT]");
            if (mj4Var != null) {
                ((tb3) mj4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + go.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return mj4Var;
    }

    public static mj4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            bk4 a = bk4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static mj4 g(Context context, bk4 bk4Var) {
        mj4 mj4Var;
        AtomicReference atomicReference = kj4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = kj4.a;
            if (atomicReference2.get() == null) {
                ?? obj = new Object();
                while (true) {
                    if (atomicReference2.compareAndSet(null, obj)) {
                        qd0.b(application);
                        qd0.e.a(obj);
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
            ps psVar = l;
            r0f.j("FirebaseApp name [DEFAULT] already exists!", !psVar.containsKey("[DEFAULT]"));
            r0f.i(context, "Application context cannot be null.");
            mj4Var = new mj4(context, "[DEFAULT]", bk4Var);
            psVar.put("[DEFAULT]", mj4Var);
        }
        mj4Var.e();
        return mj4Var;
    }

    public final void a() {
        r0f.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.a(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(hxd.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(hxd.b(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i >= 24) {
            z = lh0.j(context);
        } else {
            z = true;
        }
        String str = this.b;
        if (!z) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            AtomicReference atomicReference = lj4.b;
            if (atomicReference.get() == null) {
                lj4 lj4Var = new lj4(context);
                while (!atomicReference.compareAndSet(null, lj4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(lj4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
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
        ((tb3) this.h.get()).c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mj4)) {
            return false;
        }
        mj4 mj4Var = (mj4) obj;
        mj4Var.a();
        return this.b.equals(mj4Var.b);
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
        wn4 wn4Var = new wn4(this);
        wn4Var.a(this.b, "name");
        wn4Var.a(this.c, "options");
        return wn4Var.toString();
    }
}
