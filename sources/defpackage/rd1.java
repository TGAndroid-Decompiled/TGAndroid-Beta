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

    public rd1(Context context, rib ribVar) {
        this.b = new AtomicReference();
        this.c = new AtomicBoolean(false);
        this.h = new v69(this, (byte) 0);
        this.d = ribVar;
        this.a = xi7.s1(njc.t0).P2;
        Utilities.e.b(new rz8(this, context, (byte) 8));
    }

    public static void f(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(ljb ljbVar) {
        this.f = ljbVar;
        if (((AtomicReference) this.b).get() != null && !((AtomicBoolean) this.c).get()) {
            Utilities.e.a((v69) this.h);
            Utilities.e.c((v69) this.h, d());
        }
    }

    public final hja b(int i) {
        hja hjaVar = null;
        try {
            if (!js8.c(2, i)) {
                JSONObject S0 = ((a55) this.e).S0();
                if (S0 != null) {
                    hja b0 = ((sm9) this.d).b0(S0);
                    f("Loaded cached settings: ", S0);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!js8.c(3, i) && b0.c < currentTimeMillis) {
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
                            hjaVar = b0;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return hjaVar;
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

    public final hja c() {
        return (hja) ((AtomicReference) this.g).get();
    }

    public final long d() {
        if (((w69) this.e) == null) {
            return 750L;
        }
        int o = bna.o();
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
        e41 e41Var = (e41) this.h;
        if (e41Var != null) {
            e41Var.b();
            this.h = null;
        }
    }

    public final void g(boolean z) {
        if (((AtomicBoolean) this.c).getAndSet(z) != z) {
            if (z) {
                Utilities.e.a((v69) this.h);
                if (((w69) this.e) != null) {
                    this.e = null;
                    bm.f3(new v69(this, (byte) 1));
                    return;
                }
                return;
            }
            Utilities.e.a((v69) this.h);
            Utilities.e.c((v69) this.h, d());
        }
    }

    public final void h(long j, long j2, boolean z) {
        boolean z2;
        e41 f;
        iwb iwbVar = (iwb) this.e;
        Context context = (Context) this.b;
        if (!z) {
            e();
            return;
        }
        if (((y31) this.g) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            y31 y31Var = new y31(context, iwbVar);
            this.g = y31Var;
            y31Var.a.setAutoRepeat(true);
            ((y31) this.g).a.f(2131624005, 32, 32, null);
            ((y31) this.g).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ((y31) this.g).b.setText(kh6.a0(null, null, 2131744298, (String) this.a));
            c41 c41Var = new c41(iwbVar, context, true);
            c41Var.b = new ct0(this, (byte) 25);
            ((y31) this.g).setButton(c41Var);
            e eVar = (e) this.d;
            if (eVar != null) {
                f = e41.g(eVar, (y31) this.g, -1);
            } else {
                f = e41.f((FrameLayout) this.c, (y31) this.g, -1);
            }
            this.h = f;
        }
        if (j2 > 0) {
            ((y31) this.g).c.c(kh6.a0(null, null, 2131744297, bm.j0(Math.min(j, j2), false, false), bm.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((e41) this.h).k(true);
        }
    }

    public rd1(e eVar, String str, mta mtaVar) {
        this.b = eVar.getContext();
        this.c = null;
        this.d = eVar;
        this.e = eVar.getResourceProvider();
        this.a = str;
        this.f = mtaVar;
    }

    public rd1(Context context, FrameLayout frameLayout, iwb iwbVar, String str, Runnable runnable) {
        this.b = context;
        this.c = frameLayout;
        this.d = null;
        this.e = iwbVar;
        this.a = str;
        this.f = runnable;
    }

    public rd1(Context context, bka bkaVar, edf edfVar, sm9 sm9Var, a55 a55Var, cf3 cf3Var, y83 y83Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.g = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.b = context;
        this.c = bkaVar;
        this.d = sm9Var;
        this.e = a55Var;
        this.a = cf3Var;
        this.f = y83Var;
        atomicReference.set(kjf.t0(edfVar));
    }
}
