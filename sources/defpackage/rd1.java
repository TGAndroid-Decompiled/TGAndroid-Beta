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
public final class rd1 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public rd1(Context context, hmb hmbVar) {
        this.b = new AtomicReference();
        this.c = new AtomicBoolean(false);
        this.h = new n99(this, (byte) 0);
        this.d = hmbVar;
        this.a = pk7.u1(znc.t0).P2;
        Utilities.e.b(new d09(this, context, (byte) 14));
    }

    public static void f(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(cnb cnbVar) {
        this.f = cnbVar;
        if (((AtomicReference) this.b).get() != null && !((AtomicBoolean) this.c).get()) {
            Utilities.e.a((n99) this.h);
            Utilities.e.c((n99) this.h, d());
        }
    }

    public final nma b(int i) {
        nma nmaVar = null;
        try {
            if (!vu8.c(2, i)) {
                JSONObject T = ((cq6) this.e).T();
                if (T != null) {
                    nma Q2 = ((hm8) this.d).Q2(T);
                    f("Loaded cached settings: ", T);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!vu8.c(3, i) && Q2.c < currentTimeMillis) {
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                            return null;
                        }
                    } else {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return Q2;
                        } catch (Exception e) {
                            nmaVar = Q2;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return nmaVar;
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

    public final nma c() {
        return (nma) ((AtomicReference) this.g).get();
    }

    public final long d() {
        if (((o99) this.e) == null) {
            return 750L;
        }
        int o = hqa.o();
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
        b41 b41Var = (b41) this.h;
        if (b41Var != null) {
            b41Var.b();
            this.h = null;
        }
    }

    public final void g(boolean z) {
        if (((AtomicBoolean) this.c).getAndSet(z) != z) {
            if (z) {
                Utilities.e.a((n99) this.h);
                if (((o99) this.e) != null) {
                    this.e = null;
                    bm.g3(new n99(this, (byte) 1));
                    return;
                }
                return;
            }
            Utilities.e.a((n99) this.h);
            Utilities.e.c((n99) this.h, d());
        }
    }

    public final void h(long j, long j2, boolean z) {
        boolean z2;
        b41 f;
        k0c k0cVar = (k0c) this.e;
        Context context = (Context) this.b;
        if (!z) {
            e();
            return;
        }
        if (((v31) this.g) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            v31 v31Var = new v31(context, k0cVar);
            this.g = v31Var;
            v31Var.a.setAutoRepeat(true);
            ((v31) this.g).a.f(2131624005, 32, 32, null);
            ((v31) this.g).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ((v31) this.g).b.setText(wi6.a0(null, null, 2131744189, (String) this.a));
            z31 z31Var = new z31(k0cVar, context, true);
            z31Var.b = new ys0(this, (byte) 24);
            ((v31) this.g).setButton(z31Var);
            e eVar = (e) this.d;
            if (eVar != null) {
                f = b41.g(eVar, (v31) this.g, -1);
            } else {
                f = b41.f((FrameLayout) this.c, (v31) this.g, -1);
            }
            this.h = f;
        }
        if (j2 > 0) {
            ((v31) this.g).c.c(wi6.a0(null, null, 2131744188, bm.j0(Math.min(j, j2), false, false), bm.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((b41) this.h).k(true);
        }
    }

    public rd1(e eVar, String str, g4b g4bVar) {
        this.b = eVar.getContext();
        this.c = null;
        this.d = eVar;
        this.e = eVar.getResourceProvider();
        this.a = str;
        this.f = g4bVar;
    }

    public rd1(Context context, FrameLayout frameLayout, k0c k0cVar, String str, Runnable runnable) {
        this.b = context;
        this.c = frameLayout;
        this.d = null;
        this.e = k0cVar;
        this.a = str;
        this.f = runnable;
    }

    public rd1(Context context, jna jnaVar, lif lifVar, hm8 hm8Var, cq6 cq6Var, kf3 kf3Var, f93 f93Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.g = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.b = context;
        this.c = jnaVar;
        this.d = hm8Var;
        this.e = cq6Var;
        this.a = kf3Var;
        this.f = f93Var;
        atomicReference.set(rof.o0(lifVar));
    }
}
