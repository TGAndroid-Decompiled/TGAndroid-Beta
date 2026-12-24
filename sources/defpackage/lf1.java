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
public final class lf1 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public lf1(Context context, dub dubVar) {
        this.b = new AtomicReference();
        this.c = new AtomicBoolean(false);
        this.h = new fg9(this, (byte) 0);
        this.d = dubVar;
        this.a = pq7.v1(hwc.w0).S2;
        Utilities.e.b(new l49(this, context, (byte) 26));
    }

    public static void f(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(yub yubVar) {
        this.f = yubVar;
        if (((AtomicReference) this.b).get() != null && !((AtomicBoolean) this.c).get()) {
            Utilities.e.a((fg9) this.h);
            Utilities.e.c((fg9) this.h, d());
        }
    }

    public final eua b(int i) {
        eua euaVar = null;
        try {
            if (!j19.c(2, i)) {
                JSONObject d0 = ((ew6) this.e).d0();
                if (d0 != null) {
                    eua A2 = ((dw8) this.d).A2(d0);
                    f("Loaded cached settings: ", d0);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!j19.c(3, i) && A2.c < currentTimeMillis) {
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
                            euaVar = A2;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return euaVar;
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

    public final eua c() {
        return (eua) ((AtomicReference) this.g).get();
    }

    public final long d() {
        if (((gg9) this.e) == null) {
            return 750L;
        }
        int o = yxa.o();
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
        w51 w51Var = (w51) this.h;
        if (w51Var != null) {
            w51Var.b();
            this.h = null;
        }
    }

    public final void g(boolean z) {
        if (((AtomicBoolean) this.c).getAndSet(z) != z) {
            if (z) {
                Utilities.e.a((fg9) this.h);
                if (((gg9) this.e) != null) {
                    this.e = null;
                    cn.g3(new fg9(this, (byte) 1));
                    return;
                }
                return;
            }
            Utilities.e.a((fg9) this.h);
            Utilities.e.c((fg9) this.h, d());
        }
    }

    public final void h(long j, long j2, boolean z) {
        boolean z2;
        w51 f;
        h8c h8cVar = (h8c) this.e;
        Context context = (Context) this.b;
        if (!z) {
            e();
            return;
        }
        if (((q51) this.g) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            q51 q51Var = new q51(context, h8cVar);
            this.g = q51Var;
            q51Var.a.setAutoRepeat(true);
            ((q51) this.g).a.f(2131624005, 32, 32, null);
            ((q51) this.g).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ((q51) this.g).b.setText(xo6.a0(null, null, 2131744158, (String) this.a));
            u51 u51Var = new u51(h8cVar, context, true);
            u51Var.b = new qu0(this, (byte) 25);
            ((q51) this.g).setButton(u51Var);
            e eVar = (e) this.d;
            if (eVar != null) {
                f = w51.g(eVar, (q51) this.g, -1);
            } else {
                f = w51.f((FrameLayout) this.c, (q51) this.g, -1);
            }
            this.h = f;
        }
        if (j2 > 0) {
            ((q51) this.g).c.c(xo6.a0(null, null, 2131744157, cn.j0(Math.min(j, j2), false, false), cn.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((w51) this.h).k(true);
        }
    }

    public lf1(e eVar, String str, ccb ccbVar) {
        this.b = eVar.getContext();
        this.c = null;
        this.d = eVar;
        this.e = eVar.getResourceProvider();
        this.a = str;
        this.f = ccbVar;
    }

    public lf1(Context context, FrameLayout frameLayout, h8c h8cVar, String str, Runnable runnable) {
        this.b = context;
        this.c = frameLayout;
        this.d = null;
        this.e = h8cVar;
        this.a = str;
        this.f = runnable;
    }

    public lf1(Context context, zua zuaVar, sye syeVar, dw8 dw8Var, ew6 ew6Var, oi3 oi3Var, ub3 ub3Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.g = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.b = context;
        this.c = zuaVar;
        this.d = dw8Var;
        this.e = ew6Var;
        this.a = oi3Var;
        this.f = ub3Var;
        atomicReference.set(vrf.K1(syeVar));
    }
}
