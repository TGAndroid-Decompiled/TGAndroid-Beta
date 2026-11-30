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
public final class jc1 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public jc1(Context context, aeb aebVar) {
        this.b = new AtomicReference();
        this.c = new AtomicBoolean(false);
        this.h = new a29(this, (byte) 0);
        this.d = aebVar;
        this.a = ef7.s1(wec.t0).N2;
        Utilities.e.c(new er8(this, context, (byte) 24));
    }

    public static void f(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(veb vebVar) {
        this.f = vebVar;
        if (((AtomicReference) this.b).get() != null && !((AtomicBoolean) this.c).get()) {
            Utilities.e.a((a29) this.h);
            Utilities.e.d((a29) this.h, d());
        }
    }

    public final afa b(int i) {
        afa afaVar = null;
        try {
            if (!tn8.c(2, i)) {
                JSONObject E = ((al6) this.e).E();
                if (E != null) {
                    afa d0 = ((es8) this.d).d0(E);
                    f("Loaded cached settings: ", E);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!tn8.c(3, i) && d0.c < currentTimeMillis) {
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                            return null;
                        }
                    } else {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return d0;
                        } catch (Exception e) {
                            afaVar = d0;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return afaVar;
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

    public final afa c() {
        return (afa) ((AtomicReference) this.g).get();
    }

    public final long d() {
        if (((b29) this.e) == null) {
            return 750L;
        }
        int o = qia.o();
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
        w21 w21Var = (w21) this.h;
        if (w21Var != null) {
            w21Var.b();
            this.h = null;
        }
    }

    public final void g(boolean z) {
        if (((AtomicBoolean) this.c).getAndSet(z) != z) {
            if (z) {
                Utilities.e.a((a29) this.h);
                if (((b29) this.e) != null) {
                    this.e = null;
                    hl.d3(new a29(this, (byte) 1));
                    return;
                }
                return;
            }
            Utilities.e.a((a29) this.h);
            Utilities.e.d((a29) this.h, d());
        }
    }

    public final void h(long j, long j2, boolean z) {
        boolean z2;
        w21 f;
        trb trbVar = (trb) this.e;
        Context context = (Context) this.b;
        if (!z) {
            e();
            return;
        }
        if (((q21) this.g) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            q21 q21Var = new q21(context, trbVar);
            this.g = q21Var;
            q21Var.a.setAutoRepeat(true);
            ((q21) this.g).a.f(2131624005, 32, 32, null);
            ((q21) this.g).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ((q21) this.g).b.setText(xd6.a0(null, null, 2131744357, (String) this.a));
            u21 u21Var = new u21(trbVar, context, true);
            u21Var.b = new fv0(this, (byte) 21);
            ((q21) this.g).setButton(u21Var);
            e eVar = (e) this.d;
            if (eVar != null) {
                f = w21.g(eVar, (q21) this.g, -1);
            } else {
                f = w21.f((FrameLayout) this.c, (q21) this.g, -1);
            }
            this.h = f;
        }
        if (j2 > 0) {
            ((q21) this.g).c.c(xd6.a0(null, null, 2131744356, hl.j0(Math.min(j, j2), false, false), hl.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((w21) this.h).k(true);
        }
    }

    public jc1(e eVar, String str, jwa jwaVar) {
        this.b = eVar.getContext();
        this.c = null;
        this.d = eVar;
        this.e = eVar.getResourceProvider();
        this.a = str;
        this.f = jwaVar;
    }

    public jc1(Context context, FrameLayout frameLayout, trb trbVar, String str, Runnable runnable) {
        this.b = context;
        this.c = frameLayout;
        this.d = null;
        this.e = trbVar;
        this.a = str;
        this.f = runnable;
    }

    public jc1(Context context, ufa ufaVar, o8f o8fVar, es8 es8Var, al6 al6Var, ed3 ed3Var, b73 b73Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.g = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.b = context;
        this.c = ufaVar;
        this.d = es8Var;
        this.e = al6Var;
        this.a = ed3Var;
        this.f = b73Var;
        atomicReference.set(uef.z0(o8fVar));
    }
}
