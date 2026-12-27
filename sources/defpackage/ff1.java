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
public final class ff1 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public ff1(Context context, vtb vtbVar) {
        this.b = new AtomicReference();
        this.c = new AtomicBoolean(false);
        this.h = new ag9(this, (byte) 0);
        this.d = vtbVar;
        this.a = kq7.w1(mfe.w0).S2;
        Utilities.e.b(new g49(this, context, (byte) 26));
    }

    public static void f(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(rub rubVar) {
        this.f = rubVar;
        if (((AtomicReference) this.b).get() != null && !((AtomicBoolean) this.c).get()) {
            Utilities.e.a((ag9) this.h);
            Utilities.e.c((ag9) this.h, d());
        }
    }

    public final xta b(int i) {
        xta xtaVar = null;
        try {
            if (!g19.c(2, i)) {
                JSONObject J = ((xv6) this.e).J();
                if (J != null) {
                    xta r2 = ((c89) this.d).r2(J);
                    f("Loaded cached settings: ", J);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!g19.c(3, i) && r2.c < currentTimeMillis) {
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                            return null;
                        }
                    } else {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return r2;
                        } catch (Exception e) {
                            xtaVar = r2;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return xtaVar;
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

    public final xta c() {
        return (xta) ((AtomicReference) this.g).get();
    }

    public final long d() {
        if (((bg9) this.e) == null) {
            return 750L;
        }
        int o = pxa.o();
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
        q51 q51Var = (q51) this.h;
        if (q51Var != null) {
            q51Var.b();
            this.h = null;
        }
    }

    public final void g(boolean z) {
        if (((AtomicBoolean) this.c).getAndSet(z) != z) {
            if (z) {
                Utilities.e.a((ag9) this.h);
                if (((bg9) this.e) != null) {
                    this.e = null;
                    an.h3(new ag9(this, (byte) 1));
                    return;
                }
                return;
            }
            Utilities.e.a((ag9) this.h);
            Utilities.e.c((ag9) this.h, d());
        }
    }

    public final void h(long j, long j2, boolean z) {
        boolean z2;
        q51 f;
        krd krdVar = (krd) this.e;
        Context context = (Context) this.b;
        if (!z) {
            e();
            return;
        }
        if (((k51) this.g) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            k51 k51Var = new k51(context, krdVar);
            this.g = k51Var;
            k51Var.a.setAutoRepeat(true);
            ((k51) this.g).a.f(2131624005, 32, 32, null);
            ((k51) this.g).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ((k51) this.g).b.setText(qo6.a0(null, null, 2131744161, (String) this.a));
            o51 o51Var = new o51(krdVar, context, true);
            o51Var.b = new lu0(this, (byte) 25);
            ((k51) this.g).setButton(o51Var);
            e eVar = (e) this.d;
            if (eVar != null) {
                f = q51.g(eVar, (k51) this.g, -1);
            } else {
                f = q51.f((FrameLayout) this.c, (k51) this.g, -1);
            }
            this.h = f;
        }
        if (j2 > 0) {
            ((k51) this.g).c.c(qo6.a0(null, null, 2131744160, an.j0(Math.min(j, j2), false, false), an.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((q51) this.h).k(true);
        }
    }

    public ff1(e eVar, String str, wbb wbbVar) {
        this.b = eVar.getContext();
        this.c = null;
        this.d = eVar;
        this.e = eVar.getResourceProvider();
        this.a = str;
        this.f = wbbVar;
    }

    public ff1(Context context, FrameLayout frameLayout, krd krdVar, String str, Runnable runnable) {
        this.b = context;
        this.c = frameLayout;
        this.d = null;
        this.e = krdVar;
        this.a = str;
        this.f = runnable;
    }

    public ff1(Context context, rua ruaVar, yhg yhgVar, c89 c89Var, xv6 xv6Var, fi3 fi3Var, mb3 mb3Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.g = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.b = context;
        this.c = ruaVar;
        this.d = c89Var;
        this.e = xv6Var;
        this.a = fi3Var;
        this.f = mb3Var;
        atomicReference.set(bbh.E1(yhgVar));
    }
}
