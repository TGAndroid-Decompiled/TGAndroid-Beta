package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.Log;
import android.widget.FrameLayout;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
public final class jf1 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public jf1(Context context, ftb ftbVar) {
        this.b = new AtomicReference();
        this.c = new AtomicBoolean(false);
        this.h = new ff9(this, (byte) 0);
        this.d = ftbVar;
        this.a = cq7.w1(yuc.w0).S2;
        Utilities.e.b(new x39(this, context, (byte) 23));
    }

    public static void f(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(ztb ztbVar) {
        this.f = ztbVar;
        if (((AtomicReference) this.b).get() != null && !((AtomicBoolean) this.c).get()) {
            Utilities.e.a((ff9) this.h);
            Utilities.e.c((ff9) this.h, d());
        }
    }

    public final eta b(int i) {
        eta etaVar = null;
        try {
            if (!k09.c(2, i)) {
                JSONObject d0 = ((bw6) this.e).d0();
                if (d0 != null) {
                    eta A2 = ((dv8) this.d).A2(d0);
                    f("Loaded cached settings: ", d0);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!k09.c(3, i) && A2.c < currentTimeMillis) {
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                            return null;
                        }
                    } else {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return A2;
                        } catch (Exception e) {
                            etaVar = A2;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return etaVar;
                        }
                    }
                } else if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "No cached settings data found.", null);
                }
            }
            return null;
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final eta c() {
        return (eta) ((AtomicReference) this.g).get();
    }

    public final long d() {
        if (((gf9) this.e) == null) {
            return 750L;
        }
        int o = xwa.o();
        if (o != 1) {
            if (o != 2) {
                return 800L;
            }
            return 80L;
        }
        return 400L;
    }

    public final void e() {
        this.g = null;
        u51 u51Var = (u51) this.h;
        if (u51Var != null) {
            u51Var.b();
            this.h = null;
        }
    }

    public final void g(boolean z) {
        if (((AtomicBoolean) this.c).getAndSet(z) != z) {
            if (z) {
                Utilities.e.a((ff9) this.h);
                if (((gf9) this.e) != null) {
                    this.e = null;
                    cn.g3(new ff9(this, (byte) 1));
                    return;
                }
                return;
            }
            Utilities.e.a((ff9) this.h);
            Utilities.e.c((ff9) this.h, d());
        }
    }

    public final void h(long j, long j2, boolean z) {
        boolean z2;
        u51 f;
        z6c z6cVar = (z6c) this.e;
        Context context = (Context) this.b;
        if (!z) {
            e();
            return;
        }
        if (((o51) this.g) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            o51 o51Var = new o51(context, z6cVar);
            this.g = o51Var;
            o51Var.a.setAutoRepeat(true);
            ((o51) this.g).a.f(2131624005, 32, 32, null);
            ((o51) this.g).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ((o51) this.g).b.setText(uo6.a0(null, null, 2131744161, (String) this.a));
            s51 s51Var = new s51(z6cVar, context, true);
            s51Var.b = new pu0(this, (byte) 25);
            ((o51) this.g).setButton(s51Var);
            e eVar = (e) this.d;
            if (eVar != null) {
                f = u51.g(eVar, (o51) this.g, -1);
            } else {
                f = u51.f((FrameLayout) this.c, (o51) this.g, -1);
            }
            this.h = f;
        }
        if (j2 > 0) {
            ((o51) this.g).c.c(uo6.a0(null, null, 2131744160, cn.j0(Math.min(j, j2), false, false), cn.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((u51) this.h).k(true);
        }
    }

    public jf1(e eVar, String str, ebb ebbVar) {
        this.b = eVar.getContext();
        this.c = null;
        this.d = eVar;
        this.e = eVar.getResourceProvider();
        this.a = str;
        this.f = ebbVar;
    }

    public jf1(Context context, FrameLayout frameLayout, z6c z6cVar, String str, Runnable runnable) {
        this.b = context;
        this.c = frameLayout;
        this.d = null;
        this.e = z6cVar;
        this.a = str;
        this.f = runnable;
    }

    public jf1(Context context, zta ztaVar, jxe jxeVar, dv8 dv8Var, bw6 bw6Var, mi3 mi3Var, sb3 sb3Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.g = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.b = context;
        this.c = ztaVar;
        this.d = dv8Var;
        this.e = bw6Var;
        this.a = mi3Var;
        this.f = sb3Var;
        atomicReference.set(mqf.J1(jxeVar));
    }
}
