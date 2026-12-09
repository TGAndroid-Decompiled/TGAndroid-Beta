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
public final class sl4 {
    public static final Object k = new Object();
    public static final ot l = new hua(0);
    public final Context a;
    public final String b;
    public final hm4 c;
    public final xs2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final b86 g;
    public final g59 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public sl4(Context context, String str, hm4 hm4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        o5f.f(str);
        this.b = str;
        this.c = hm4Var;
        vb0 vb0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList B = new i37(context, new fid(ComponentDiscoveryService.class, (byte) 23), false, (byte) 15).B();
        Trace.endSection();
        Trace.beginSection("Runtime");
        chc chcVar = chc.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(B);
        arrayList.add(new ss2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new ss2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(fs2.c(context, Context.class, new Class[0]));
        arrayList2.add(fs2.c(this, sl4.class, new Class[0]));
        arrayList2.add(fs2.c(hm4Var, hm4.class, new Class[0]));
        kjf kjfVar = new kjf((byte) 15);
        if ((Build.VERSION.SDK_INT >= 24 ? ti0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(fs2.c(vb0Var, vb0.class, new Class[0]));
        }
        xs2 xs2Var = new xs2(chcVar, arrayList, arrayList2, kjfVar);
        this.d = xs2Var;
        Trace.endSection();
        this.g = new b86(new ws2(this, context, (byte) 2));
        this.h = xs2Var.c(rd3.class);
        pl4 pl4Var = new pl4(this);
        a();
        if (atomicBoolean.get()) {
            ye0.e.a.get();
        }
        copyOnWriteArrayList.add(pl4Var);
        Trace.endSection();
    }

    public static sl4 c() {
        sl4 sl4Var;
        synchronized (k) {
            sl4Var = (sl4) l.get("[DEFAULT]");
            if (sl4Var != null) {
                ((rd3) sl4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + fp.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return sl4Var;
    }

    public static sl4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            hm4 a = hm4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static sl4 g(Context context, hm4 hm4Var) {
        sl4 sl4Var;
        AtomicReference atomicReference = ql4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = ql4.a;
            if (atomicReference2.get() == null) {
                ?? obj = new Object();
                while (true) {
                    if (atomicReference2.compareAndSet(null, obj)) {
                        ye0.b(application);
                        ye0.e.a(obj);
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
            ot otVar = l;
            o5f.j("FirebaseApp name [DEFAULT] already exists!", !otVar.containsKey("[DEFAULT]"));
            o5f.i(context, "Application context cannot be null.");
            sl4Var = new sl4(context, "[DEFAULT]", hm4Var);
            otVar.put("[DEFAULT]", sl4Var);
        }
        sl4Var.e();
        return sl4Var;
    }

    public final void a() {
        o5f.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.a(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(x1e.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(x1e.b(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i >= 24) {
            z = ti0.k(context);
        } else {
            z = true;
        }
        String str = this.b;
        if (!z) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            AtomicReference atomicReference = rl4.b;
            if (atomicReference.get() == null) {
                rl4 rl4Var = new rl4(context);
                while (!atomicReference.compareAndSet(null, rl4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(rl4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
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
        ((rd3) this.h.get()).c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sl4)) {
            return false;
        }
        sl4 sl4Var = (sl4) obj;
        sl4Var.a();
        return this.b.equals(sl4Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        z83 z83Var = (z83) this.g.get();
        synchronized (z83Var) {
            z = z83Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        kt4 kt4Var = new kt4(this);
        kt4Var.d(this.b, "name");
        kt4Var.d(this.c, "options");
        return kt4Var.toString();
    }
}
