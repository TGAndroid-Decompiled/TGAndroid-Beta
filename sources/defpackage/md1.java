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
public final class md1 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public md1(Context context, vhb vhbVar) {
        this.b = new AtomicReference();
        this.c = new AtomicBoolean(false);
        this.h = new o59(this, (byte) 0);
        this.d = vhbVar;
        this.a = qh7.s1(uic.t0).P2;
        Utilities.e.b(new zy8(this, context, (byte) 5));
    }

    public static void f(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(pib pibVar) {
        this.f = pibVar;
        if (((AtomicReference) this.b).get() != null && !((AtomicBoolean) this.c).get()) {
            Utilities.e.a((o59) this.h);
            Utilities.e.c((o59) this.h, d());
        }
    }

    public final mia b(int i) {
        mia miaVar = null;
        try {
            if (!er8.c(2, i)) {
                JSONObject S0 = ((v35) this.e).S0();
                if (S0 != null) {
                    mia o0 = ((cp8) this.d).o0(S0);
                    f("Loaded cached settings: ", S0);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!er8.c(3, i) && o0.c < currentTimeMillis) {
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                            return null;
                        }
                    } else {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return o0;
                        } catch (Exception e) {
                            miaVar = o0;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return miaVar;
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

    public final mia c() {
        return (mia) ((AtomicReference) this.g).get();
    }

    public final long d() {
        if (((p59) this.e) == null) {
            return 750L;
        }
        int o = fma.o();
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
        z31 z31Var = (z31) this.h;
        if (z31Var != null) {
            z31Var.b();
            this.h = null;
        }
    }

    public final void g(boolean z) {
        if (((AtomicBoolean) this.c).getAndSet(z) != z) {
            if (z) {
                Utilities.e.a((o59) this.h);
                if (((p59) this.e) != null) {
                    this.e = null;
                    ul.e3(new o59(this, (byte) 1));
                    return;
                }
                return;
            }
            Utilities.e.a((o59) this.h);
            Utilities.e.c((o59) this.h, d());
        }
    }

    public final void h(long j, long j2, boolean z) {
        boolean z2;
        z31 f;
        nvb nvbVar = (nvb) this.e;
        Context context = (Context) this.b;
        if (!z) {
            e();
            return;
        }
        if (((t31) this.g) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            t31 t31Var = new t31(context, nvbVar);
            this.g = t31Var;
            t31Var.a.setAutoRepeat(true);
            ((t31) this.g).a.f(2131624005, 32, 32, null);
            ((t31) this.g).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ((t31) this.g).b.setText(fg6.a0(null, null, 2131744307, (String) this.a));
            x31 x31Var = new x31(nvbVar, context, true);
            x31Var.b = new ys0(this, (byte) 23);
            ((t31) this.g).setButton(x31Var);
            e eVar = (e) this.d;
            if (eVar != null) {
                f = z31.g(eVar, (t31) this.g, -1);
            } else {
                f = z31.f((FrameLayout) this.c, (t31) this.g, -1);
            }
            this.h = f;
        }
        if (j2 > 0) {
            ((t31) this.g).c.c(fg6.a0(null, null, 2131744306, ul.j0(Math.min(j, j2), false, false), ul.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((z31) this.h).k(true);
        }
    }

    public md1(e eVar, String str, eva evaVar) {
        this.b = eVar.getContext();
        this.c = null;
        this.d = eVar;
        this.e = eVar.getResourceProvider();
        this.a = str;
        this.f = evaVar;
    }

    public md1(Context context, FrameLayout frameLayout, nvb nvbVar, String str, Runnable runnable) {
        this.b = context;
        this.c = frameLayout;
        this.d = null;
        this.e = nvbVar;
        this.a = str;
        this.f = runnable;
    }

    public md1(Context context, gja gjaVar, lcf lcfVar, cp8 cp8Var, v35 v35Var, xe3 xe3Var, t83 t83Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.g = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.b = context;
        this.c = gjaVar;
        this.d = cp8Var;
        this.e = v35Var;
        this.a = xe3Var;
        this.f = t83Var;
        atomicReference.set(rif.w0(lcfVar));
    }
}
