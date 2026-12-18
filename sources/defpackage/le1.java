package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.util.Log;
import android.widget.FrameLayout;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
public final class le1 {
    public final Object a;
    public final Object b;
    public final Object c;
    public Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public le1() {
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new PointF(Float.NaN, Float.NaN);
        this.g = new Matrix();
        this.h = new float[2];
    }

    public static void f(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(wsb wsbVar) {
        this.f = wsbVar;
        if (((AtomicReference) this.a).get() != null && !((AtomicBoolean) this.b).get()) {
            Utilities.e.a((me9) this.h);
            Utilities.e.c((me9) this.h, d());
        }
    }

    public final nsa b(int i) {
        nsa nsaVar = null;
        try {
            if (!wz8.c(2, i)) {
                JSONObject f0 = ((uu6) this.d).f0();
                if (f0 != null) {
                    nsa r2 = ((it8) this.c).r2(f0);
                    f("Loaded cached settings: ", f0);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!wz8.c(3, i) && r2.c < currentTimeMillis) {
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
                            nsaVar = r2;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return nsaVar;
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

    public final nsa c() {
        return (nsa) ((AtomicReference) this.g).get();
    }

    public final long d() {
        if (((ne9) this.d) == null) {
            return 750L;
        }
        int o = hwa.o();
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
        w41 w41Var = (w41) this.h;
        if (w41Var != null) {
            w41Var.b();
            this.h = null;
        }
    }

    public final void g(Canvas canvas) {
        float[] fArr = (float[]) this.h;
        Matrix matrix = (Matrix) this.g;
        PointF pointF = (PointF) this.f;
        if (Float.isNaN(pointF.x)) {
            canvas.getMatrix(matrix);
            fArr[1] = 0.0f;
            fArr[0] = 0.0f;
            matrix.mapPoints(fArr);
            pointF.set(fArr[0], fArr[1]);
        }
    }

    public final void h(boolean z) {
        if (((AtomicBoolean) this.b).getAndSet(z) != z) {
            if (z) {
                Utilities.e.a((me9) this.h);
                if (((ne9) this.d) != null) {
                    this.d = null;
                    cm.f3(new me9(this, (byte) 1));
                    return;
                }
                return;
            }
            Utilities.e.a((me9) this.h);
            Utilities.e.c((me9) this.h, d());
        }
    }

    public final void i(long j, long j2, boolean z) {
        boolean z2;
        w41 f;
        f6c f6cVar = (f6c) this.d;
        Context context = (Context) this.a;
        if (!z) {
            e();
            return;
        }
        if (((q41) this.g) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            q41 q41Var = new q41(context, f6cVar);
            this.g = q41Var;
            q41Var.a.setAutoRepeat(true);
            ((q41) this.g).a.f(2131624005, 32, 32, null);
            ((q41) this.g).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ((q41) this.g).b.setText(on6.a0(null, null, 2131744232, (String) this.e));
            u41 u41Var = new u41(f6cVar, context, true);
            u41Var.b = new rt0(this, (byte) 23);
            ((q41) this.g).setButton(u41Var);
            e eVar = (e) this.c;
            if (eVar != null) {
                f = w41.g(eVar, (q41) this.g, -1);
            } else {
                f = w41.f((FrameLayout) this.b, (q41) this.g, -1);
            }
            this.h = f;
        }
        if (j2 > 0) {
            ((q41) this.g).c.c(on6.a0(null, null, 2131744231, cm.j0(Math.min(j, j2), false, false), cm.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((w41) this.h).k(true);
        }
    }

    public le1(e eVar, String str, f5b f5bVar) {
        this.a = eVar.getContext();
        this.b = null;
        this.c = eVar;
        this.d = eVar.getResourceProvider();
        this.e = str;
        this.f = f5bVar;
    }

    public le1(Context context, asb asbVar) {
        this.a = new AtomicReference();
        this.b = new AtomicBoolean(false);
        this.h = new me9(this, (byte) 0);
        this.c = asbVar;
        this.e = ep7.s1(ztc.w0).S2;
        Utilities.e.b(new k39(this, context, (byte) 22));
    }

    public le1(Context context, ita itaVar, ewe eweVar, it8 it8Var, uu6 uu6Var, ha5 ha5Var, qa3 qa3Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.g = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.a = context;
        this.b = itaVar;
        this.c = it8Var;
        this.d = uu6Var;
        this.e = ha5Var;
        this.f = qa3Var;
        atomicReference.set(ipf.I1(eweVar));
    }

    public le1(Context context, FrameLayout frameLayout, f6c f6cVar, String str, Runnable runnable) {
        this.a = context;
        this.b = frameLayout;
        this.c = null;
        this.d = f6cVar;
        this.e = str;
        this.f = runnable;
    }
}
