package defpackage;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
public final class d19 {
    public final AtomicReference a;
    public final Object b;
    public final Object c;
    public Object d;
    public final Object e;
    public Object f;
    public Object g;
    public final Object h;

    public d19(Context context, ddb ddbVar) {
        this.a = new AtomicReference();
        this.b = new AtomicBoolean(false);
        this.h = new a19(this, (byte) 0);
        this.c = ddbVar;
        this.e = ye7.t1(aec.t0).N2;
        Utilities.e.c(new lr8(this, context, (byte) 21));
    }

    public static void e(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(xdb xdbVar) {
        this.f = xdbVar;
        if (this.a.get() != null && !((AtomicBoolean) this.b).get()) {
            Utilities.e.a((a19) this.h);
            Utilities.e.d((a19) this.h, d());
        }
    }

    public final aea b(int i) {
        aea aeaVar = null;
        try {
            if (!um8.c(2, i)) {
                JSONObject E = ((rk6) this.e).E();
                if (E != null) {
                    aea d0 = ((dr8) this.d).d0(E);
                    e("Loaded cached settings: ", E);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!um8.c(3, i) && d0.c < currentTimeMillis) {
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
                            aeaVar = d0;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return aeaVar;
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

    public final aea c() {
        return (aea) this.a.get();
    }

    public final long d() {
        if (((b19) this.d) == null) {
            return 750L;
        }
        int o = rha.o();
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
                Utilities.e.a((a19) this.h);
                if (((b19) this.d) != null) {
                    this.d = null;
                    hm.c3(new a19(this, (byte) 1));
                    return;
                }
                return;
            }
            Utilities.e.a((a19) this.h);
            Utilities.e.d((a19) this.h, d());
        }
    }

    public d19(Context context, uea ueaVar, i7f i7fVar, dr8 dr8Var, rk6 rk6Var, ae3 ae3Var, x73 x73Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.a = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.b = context;
        this.c = ueaVar;
        this.d = dr8Var;
        this.e = rk6Var;
        this.f = ae3Var;
        this.g = x73Var;
        atomicReference.set(odf.z0(i7fVar));
    }
}
