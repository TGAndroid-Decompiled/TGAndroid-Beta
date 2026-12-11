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

    public rd1(Context context, kib kibVar) {
        this.b = new AtomicReference();
        this.c = new AtomicBoolean(false);
        this.h = new l69(this, (byte) 0);
        this.d = kibVar;
        this.a = li7.s1(djc.t0).P2;
        Utilities.e.b(new iz8(this, context, (byte) 8));
    }

    public static void f(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(gjb gjbVar) {
        this.f = gjbVar;
        if (((AtomicReference) this.b).get() != null && !((AtomicBoolean) this.c).get()) {
            Utilities.e.a((l69) this.h);
            Utilities.e.c((l69) this.h, d());
        }
    }

    public final aja b(int i) {
        aja ajaVar = null;
        try {
            if (!zr8.c(2, i)) {
                JSONObject T0 = ((no6) this.e).T0();
                if (T0 != null) {
                    aja X = ((q79) this.d).X(T0);
                    f("Loaded cached settings: ", T0);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!zr8.c(3, i) && X.c < currentTimeMillis) {
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                            return null;
                        }
                    } else {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return X;
                        } catch (Exception e) {
                            ajaVar = X;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return ajaVar;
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

    public final aja c() {
        return (aja) ((AtomicReference) this.g).get();
    }

    public final long d() {
        if (((m69) this.e) == null) {
            return 750L;
        }
        int o = uma.o();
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
                Utilities.e.a((l69) this.h);
                if (((m69) this.e) != null) {
                    this.e = null;
                    am.f3(new l69(this, (byte) 1));
                    return;
                }
                return;
            }
            Utilities.e.a((l69) this.h);
            Utilities.e.c((l69) this.h, d());
        }
    }

    public final void h(long j, long j2, boolean z) {
        boolean z2;
        e41 f;
        ewb ewbVar = (ewb) this.e;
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
            y31 y31Var = new y31(context, ewbVar);
            this.g = y31Var;
            y31Var.a.setAutoRepeat(true);
            ((y31) this.g).a.f(2131624005, 32, 32, null);
            ((y31) this.g).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ((y31) this.g).b.setText(jh6.a0(null, null, 2131744284, (String) this.a));
            c41 c41Var = new c41(ewbVar, context, true);
            c41Var.b = new ct0(this, (byte) 24);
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
            ((y31) this.g).c.c(jh6.a0(null, null, 2131744283, am.j0(Math.min(j, j2), false, false), am.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((e41) this.h).k(true);
        }
    }

    public rd1(e eVar, String str, fta ftaVar) {
        this.b = eVar.getContext();
        this.c = null;
        this.d = eVar;
        this.e = eVar.getResourceProvider();
        this.a = str;
        this.f = ftaVar;
    }

    public rd1(Context context, FrameLayout frameLayout, ewb ewbVar, String str, Runnable runnable) {
        this.b = context;
        this.c = frameLayout;
        this.d = null;
        this.e = ewbVar;
        this.a = str;
        this.f = runnable;
    }

    public rd1(Context context, uja ujaVar, wcf wcfVar, q79 q79Var, no6 no6Var, af3 af3Var, w83 w83Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.g = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.b = context;
        this.c = ujaVar;
        this.d = q79Var;
        this.e = no6Var;
        this.a = af3Var;
        this.f = w83Var;
        atomicReference.set(cjf.w0(wcfVar));
    }
}
