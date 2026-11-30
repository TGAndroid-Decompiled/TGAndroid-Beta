package defpackage;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
public final class v09 {
    public final AtomicReference a;
    public final Object b;
    public final Object c;
    public Object d;
    public final Object e;
    public Object f;
    public Object g;
    public final Object h;

    public v09(Context context, vcb vcbVar) {
        this.a = new AtomicReference();
        this.b = new AtomicBoolean(false);
        this.h = new s09(this, (byte) 0);
        this.c = vcbVar;
        this.e = ce7.s1(pdc.t0).N2;
        Utilities.e.c(new wp8(this, context, (byte) 23));
    }

    public static void e(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(odb odbVar) {
        this.f = odbVar;
        if (this.a.get() != null && !((AtomicBoolean) this.b).get()) {
            Utilities.e.a((s09) this.h);
            Utilities.e.d((s09) this.h, d());
        }
    }

    public final uda b(int i) {
        uda udaVar = null;
        try {
            if (!km8.c(2, i)) {
                JSONObject F = ((wj6) this.e).F();
                if (F != null) {
                    uda c0 = ((gh9) this.d).c0(F);
                    e("Loaded cached settings: ", F);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!km8.c(3, i) && c0.c < currentTimeMillis) {
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                            return null;
                        }
                    } else {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return c0;
                        } catch (Exception e) {
                            udaVar = c0;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return udaVar;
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

    public final uda c() {
        return (uda) this.a.get();
    }

    public final long d() {
        if (((t09) this.d) == null) {
            return 750L;
        }
        int o = kha.o();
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
                Utilities.e.a((s09) this.h);
                if (((t09) this.d) != null) {
                    this.d = null;
                    gl.d3(new s09(this, (byte) 1));
                    return;
                }
                return;
            }
            Utilities.e.a((s09) this.h);
            Utilities.e.d((s09) this.h, d());
        }
    }

    public v09(Context context, oea oeaVar, w6f w6fVar, gh9 gh9Var, wj6 wj6Var, bd3 bd3Var, y63 y63Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.a = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.b = context;
        this.c = oeaVar;
        this.d = gh9Var;
        this.e = wj6Var;
        this.f = bd3Var;
        this.g = y63Var;
        atomicReference.set(cdf.z0(w6fVar));
    }
}
