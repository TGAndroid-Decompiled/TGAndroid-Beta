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

    public hd1(Context context, yfb yfbVar) {
        this.b = new AtomicReference();
        this.c = new AtomicBoolean(false);
        this.h = new v39(this, (byte) 0);
        this.d = yfbVar;
        this.a = ah7.s1(ygc.t0).P2;
        Utilities.e.b(new ns8(this, context, (byte) 25));
    }

    public static void f(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(tgb tgbVar) {
        this.f = tgbVar;
        if (((AtomicReference) this.b).get() != null && !((AtomicBoolean) this.c).get()) {
            Utilities.e.a((v39) this.h);
            Utilities.e.c((v39) this.h, d());
        }
    }

    public final uga b(int i) {
        uga ugaVar = null;
        try {
            if (!op8.c(2, i)) {
                JSONObject N0 = ((if9) this.e).N0();
                if (N0 != null) {
                    uga b0 = ((yt8) this.d).b0(N0);
                    f("Loaded cached settings: ", N0);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!op8.c(3, i) && b0.c < currentTimeMillis) {
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                            return null;
                        }
                    } else {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return b0;
                        } catch (Exception e) {
                            ugaVar = b0;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return ugaVar;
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

    public final uga c() {
        return (uga) ((AtomicReference) this.g).get();
    }

    public final long d() {
        if (((w39) this.e) == null) {
            return 750L;
        }
        int o = mka.o();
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
                Utilities.e.a((v39) this.h);
                if (((w39) this.e) != null) {
                    this.e = null;
                    pl.e3(new v39(this, (byte) 1));
                    return;
                }
                return;
            }
            Utilities.e.a((v39) this.h);
            Utilities.e.c((v39) this.h, d());
        }
    }

    public final void h(long j, long j2, boolean z) {
        boolean z2;
        u31 f;
        stb stbVar = (stb) this.e;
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
            o31 o31Var = new o31(context, stbVar);
            this.g = o31Var;
            o31Var.a.setAutoRepeat(true);
            ((o31) this.g).a.f(2131624005, 32, 32, null);
            ((o31) this.g).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ((o31) this.g).b.setText(qf6.a0(null, null, 2131744349, (String) this.a));
            s31 s31Var = new s31(stbVar, context, true);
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
            ((o31) this.g).c.c(qf6.a0(null, null, 2131744348, pl.j0(Math.min(j, j2), false, false), pl.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((u31) this.h).k(true);
        }
    }

    public hd1(e eVar, String str, hya hyaVar) {
        this.b = eVar.getContext();
        this.c = null;
        this.d = eVar;
        this.e = eVar.getResourceProvider();
        this.a = str;
        this.f = hyaVar;
    }

    public hd1(Context context, FrameLayout frameLayout, stb stbVar, String str, Runnable runnable) {
        this.b = context;
        this.c = frameLayout;
        this.d = null;
        this.e = stbVar;
        this.a = str;
        this.f = runnable;
    }

    public hd1(Context context, oha ohaVar, qaf qafVar, yt8 yt8Var, if9 if9Var, se3 se3Var, p83 p83Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.g = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.b = context;
        this.c = ohaVar;
        this.d = yt8Var;
        this.e = if9Var;
        this.a = se3Var;
        this.f = p83Var;
        atomicReference.set(wgf.z0(qafVar));
    }
}
