package defpackage;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
public final class n39 {
    public final AtomicReference a;
    public final Object b;
    public final Object c;
    public Object d;
    public final Object e;
    public Object f;
    public Object g;
    public final Object h;

    public n39(Context context, ycb ycbVar) {
        this.a = new AtomicReference();
        this.b = new AtomicBoolean(false);
        this.h = new k39(this, (byte) 0);
        this.c = ycbVar;
        this.e = gg7.w1(zhf.w0).S2;
        Utilities.e.b(new as8(this, context, (byte) 28));
    }

    public static void e(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(tdb tdbVar) {
        this.f = tdbVar;
        if (this.a.get() != null && !((AtomicBoolean) this.b).get()) {
            Utilities.e.a((k39) this.h);
            Utilities.e.c((k39) this.h, d());
        }
    }

    public final xea b(int i) {
        xea xeaVar = null;
        try {
            if (!qp8.c(2, i)) {
                JSONObject u0 = ((tq9) this.e).u0();
                if (u0 != null) {
                    xea o2 = ((fx6) this.d).o2(u0);
                    e("Loaded cached settings: ", u0);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!qp8.c(3, i) && o2.c < currentTimeMillis) {
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                            return null;
                        }
                    } else {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return o2;
                        } catch (Exception e) {
                            xeaVar = o2;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return xeaVar;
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

    public final xea c() {
        return (xea) this.a.get();
    }

    public final long d() {
        if (((l39) this.d) == null) {
            return 750L;
        }
        int o = oia.o();
        if (o != 1) {
            if (o != 2) {
                return 800L;
            }
            return 80L;
        }
        return 400L;
    }

    public final void f(boolean z) {
        if (((AtomicBoolean) this.b).getAndSet(z) != z) {
            if (z) {
                Utilities.e.a((k39) this.h);
                if (((l39) this.d) != null) {
                    this.d = null;
                    pm.h3(new k39(this, (byte) 1));
                    return;
                }
                return;
            }
            Utilities.e.a((k39) this.h);
            Utilities.e.c((k39) this.h, d());
        }
    }

    public n39(Context context, rfa rfaVar, hsi hsiVar, fx6 fx6Var, tq9 tq9Var, ud3 ud3Var, b73 b73Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.a = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.b = context;
        this.c = rfaVar;
        this.d = fx6Var;
        this.e = tq9Var;
        this.f = ud3Var;
        this.g = b73Var;
        atomicReference.set(wii.h(hsiVar));
    }
}
