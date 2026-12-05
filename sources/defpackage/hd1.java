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
public final class hd1 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public hd1(Context context, lhb lhbVar) {
        this.b = new AtomicReference();
        this.c = new AtomicBoolean(false);
        this.h = new f59(this, (byte) 0);
        this.d = lhbVar;
        this.a = kh7.s1(nic.t0).P2;
        Utilities.e.b(new qy8(this, context, (byte) 5));
    }

    public static void f(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(gib gibVar) {
        this.f = gibVar;
        if (((AtomicReference) this.b).get() != null && !((AtomicBoolean) this.c).get()) {
            Utilities.e.a((f59) this.h);
            Utilities.e.c((f59) this.h, d());
        }
    }

    public final bia b(int i) {
        bia biaVar = null;
        try {
            if (!xq8.c(2, i)) {
                JSONObject M0 = ((ng9) this.e).M0();
                if (M0 != null) {
                    bia e0 = ((vp8) this.d).e0(M0);
                    f("Loaded cached settings: ", M0);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!xq8.c(3, i) && e0.c < currentTimeMillis) {
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                            return null;
                        }
                    } else {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return e0;
                        } catch (Exception e) {
                            biaVar = e0;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return biaVar;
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

    public final bia c() {
        return (bia) ((AtomicReference) this.g).get();
    }

    public final long d() {
        if (((g59) this.e) == null) {
            return 750L;
        }
        int o = tla.o();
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
        u31 u31Var = (u31) this.h;
        if (u31Var != null) {
            u31Var.b();
            this.h = null;
        }
    }

    public final void g(boolean z) {
        if (((AtomicBoolean) this.c).getAndSet(z) != z) {
            if (z) {
                Utilities.e.a((f59) this.h);
                if (((g59) this.e) != null) {
                    this.e = null;
                    pl.e3(new f59(this, (byte) 1));
                    return;
                }
                return;
            }
            Utilities.e.a((f59) this.h);
            Utilities.e.c((f59) this.h, d());
        }
    }

    public final void h(long j, long j2, boolean z) {
        boolean z2;
        u31 f;
        hvb hvbVar = (hvb) this.e;
        Context context = (Context) this.b;
        if (!z) {
            e();
            return;
        }
        if (((o31) this.g) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            o31 o31Var = new o31(context, hvbVar);
            this.g = o31Var;
            o31Var.a.setAutoRepeat(true);
            ((o31) this.g).a.f(2131624005, 32, 32, null);
            ((o31) this.g).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ((o31) this.g).b.setText(ag6.a0(null, null, 2131744306, (String) this.a));
            s31 s31Var = new s31(hvbVar, context, true);
            s31Var.b = new ts0(this, (byte) 23);
            ((o31) this.g).setButton(s31Var);
            e eVar = (e) this.d;
            if (eVar != null) {
                f = u31.g(eVar, (o31) this.g, -1);
            } else {
                f = u31.f((FrameLayout) this.c, (o31) this.g, -1);
            }
            this.h = f;
        }
        if (j2 > 0) {
            ((o31) this.g).c.c(ag6.a0(null, null, 2131744305, pl.j0(Math.min(j, j2), false, false), pl.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((u31) this.h).k(true);
        }
    }

    public hd1(e eVar, String str, wua wuaVar) {
        this.b = eVar.getContext();
        this.c = null;
        this.d = eVar;
        this.e = eVar.getResourceProvider();
        this.a = str;
        this.f = wuaVar;
    }

    public hd1(Context context, FrameLayout frameLayout, hvb hvbVar, String str, Runnable runnable) {
        this.b = context;
        this.c = frameLayout;
        this.d = null;
        this.e = hvbVar;
        this.a = str;
        this.f = runnable;
    }

    public hd1(Context context, via viaVar, fcf fcfVar, vp8 vp8Var, ng9 ng9Var, re3 re3Var, o83 o83Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.g = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.b = context;
        this.c = viaVar;
        this.d = vp8Var;
        this.e = ng9Var;
        this.a = re3Var;
        this.f = o83Var;
        atomicReference.set(lif.z0(fcfVar));
    }
}
