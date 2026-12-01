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
public final class uc1 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public uc1(Context context, cfb cfbVar) {
        this.b = new AtomicReference();
        this.c = new AtomicBoolean(false);
        this.h = new a39(this, (byte) 0);
        this.d = cfbVar;
        this.a = fg7.s1(yfc.t0).N2;
        Utilities.e.c(new fs8(this, context, (byte) 24));
    }

    public static void f(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(wfb wfbVar) {
        this.f = wfbVar;
        if (((AtomicReference) this.b).get() != null && !((AtomicBoolean) this.c).get()) {
            Utilities.e.a((a39) this.h);
            Utilities.e.d((a39) this.h, d());
        }
    }

    public final bga b(int i) {
        bga bgaVar = null;
        try {
            if (!vo8.c(2, i)) {
                JSONObject N0 = ((xl6) this.e).N0();
                if (N0 != null) {
                    bga k0 = ((fc9) this.d).k0(N0);
                    f("Loaded cached settings: ", N0);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!vo8.c(3, i) && k0.c < currentTimeMillis) {
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                            return null;
                        }
                    } else {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return k0;
                        } catch (Exception e) {
                            bgaVar = k0;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return bgaVar;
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

    public final bga c() {
        return (bga) ((AtomicReference) this.g).get();
    }

    public final long d() {
        if (((b39) this.e) == null) {
            return 750L;
        }
        int o = sja.o();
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
        h31 h31Var = (h31) this.h;
        if (h31Var != null) {
            h31Var.b();
            this.h = null;
        }
    }

    public final void g(boolean z) {
        if (((AtomicBoolean) this.c).getAndSet(z) != z) {
            if (z) {
                Utilities.e.a((a39) this.h);
                if (((b39) this.e) != null) {
                    this.e = null;
                    gl.d3(new a39(this, (byte) 1));
                    return;
                }
                return;
            }
            Utilities.e.a((a39) this.h);
            Utilities.e.d((a39) this.h, d());
        }
    }

    public final void h(long j, long j2, boolean z) {
        boolean z2;
        h31 f;
        vsb vsbVar = (vsb) this.e;
        Context context = (Context) this.b;
        if (!z) {
            e();
            return;
        }
        if (((b31) this.g) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            b31 b31Var = new b31(context, vsbVar);
            this.g = b31Var;
            b31Var.a.setAutoRepeat(true);
            ((b31) this.g).a.f(2131624005, 32, 32, null);
            ((b31) this.g).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ((b31) this.g).b.setText(ue6.a0(null, null, 2131744357, (String) this.a));
            f31 f31Var = new f31(vsbVar, context, true);
            f31Var.b = new gs0(this, (byte) 23);
            ((b31) this.g).setButton(f31Var);
            e eVar = (e) this.d;
            if (eVar != null) {
                f = h31.g(eVar, (b31) this.g, -1);
            } else {
                f = h31.f((FrameLayout) this.c, (b31) this.g, -1);
            }
            this.h = f;
        }
        if (j2 > 0) {
            ((b31) this.g).c.c(ue6.a0(null, null, 2131744356, gl.j0(Math.min(j, j2), false, false), gl.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((h31) this.h).k(true);
        }
    }

    public uc1(e eVar, String str, kxa kxaVar) {
        this.b = eVar.getContext();
        this.c = null;
        this.d = eVar;
        this.e = eVar.getResourceProvider();
        this.a = str;
        this.f = kxaVar;
    }

    public uc1(Context context, FrameLayout frameLayout, vsb vsbVar, String str, Runnable runnable) {
        this.b = context;
        this.c = frameLayout;
        this.d = null;
        this.e = vsbVar;
        this.a = str;
        this.f = runnable;
    }

    public uc1(Context context, vga vgaVar, n9f n9fVar, fc9 fc9Var, xl6 xl6Var, yd3 yd3Var, v73 v73Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.g = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.b = context;
        this.c = vgaVar;
        this.d = fc9Var;
        this.e = xl6Var;
        this.a = yd3Var;
        this.f = v73Var;
        atomicReference.set(tff.y0(n9fVar));
    }
}
