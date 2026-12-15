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
public final class ud1 {
    public final Object a;
    public final Object b;
    public final Object c;
    public Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public ud1() {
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

    public final void a(zkb zkbVar) {
        this.f = zkbVar;
        if (((AtomicReference) this.a).get() != null && !((AtomicBoolean) this.b).get()) {
            Utilities.e.a((p79) this.h);
            Utilities.e.c((p79) this.h, d());
        }
    }

    public final nka b(int i) {
        nka nkaVar = null;
        try {
            if (!ct8.c(2, i)) {
                JSONObject R = ((xi9) this.d).R();
                if (R != null) {
                    nka N2 = ((iv8) this.c).N2(R);
                    f("Loaded cached settings: ", R);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!ct8.c(3, i) && N2.c < currentTimeMillis) {
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                            return null;
                        }
                    } else {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return N2;
                        } catch (Exception e) {
                            nkaVar = N2;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return nkaVar;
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

    public final nka c() {
        return (nka) ((AtomicReference) this.g).get();
    }

    public final long d() {
        if (((q79) this.d) == null) {
            return 750L;
        }
        int o = goa.o();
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
                Utilities.e.a((p79) this.h);
                if (((q79) this.d) != null) {
                    this.d = null;
                    bm.f3(new p79(this, (byte) 1));
                    return;
                }
                return;
            }
            Utilities.e.a((p79) this.h);
            Utilities.e.c((p79) this.h, d());
        }
    }

    public final void i(long j, long j2, boolean z) {
        boolean z2;
        e41 f;
        yxb yxbVar = (yxb) this.d;
        Context context = (Context) this.a;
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
            y31 y31Var = new y31(context, yxbVar);
            this.g = y31Var;
            y31Var.a.setAutoRepeat(true);
            ((y31) this.g).a.f(2131624005, 32, 32, null);
            ((y31) this.g).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ((y31) this.g).b.setText(hi6.a0(null, null, 2131744268, (String) this.e));
            c41 c41Var = new c41(yxbVar, context, true);
            c41Var.b = new ct0(this, (byte) 24);
            ((y31) this.g).setButton(c41Var);
            e eVar = (e) this.c;
            if (eVar != null) {
                f = e41.g(eVar, (y31) this.g, -1);
            } else {
                f = e41.f((FrameLayout) this.b, (y31) this.g, -1);
            }
            this.h = f;
        }
        if (j2 > 0) {
            ((y31) this.g).c.c(hi6.a0(null, null, 2131744267, bm.j0(Math.min(j, j2), false, false), bm.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((e41) this.h).k(true);
        }
    }

    public ud1(e eVar, String str, gxa gxaVar) {
        this.a = eVar.getContext();
        this.b = null;
        this.c = eVar;
        this.d = eVar.getResourceProvider();
        this.e = str;
        this.f = gxaVar;
    }

    public ud1(Context context, ekb ekbVar) {
        this.a = new AtomicReference();
        this.b = new AtomicBoolean(false);
        this.h = new p79(this, (byte) 0);
        this.c = ekbVar;
        this.e = lj7.s1(dlc.t0).P2;
        Utilities.e.b(new wz8(this, context, (byte) 9));
    }

    public ud1(Context context, hla hlaVar, yef yefVar, iv8 iv8Var, xi9 xi9Var, pv2 pv2Var, k93 k93Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.g = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.a = context;
        this.b = hlaVar;
        this.c = iv8Var;
        this.d = xi9Var;
        this.e = pv2Var;
        this.f = k93Var;
        atomicReference.set(elf.i0(yefVar));
    }

    public ud1(Context context, FrameLayout frameLayout, yxb yxbVar, String str, Runnable runnable) {
        this.a = context;
        this.b = frameLayout;
        this.c = null;
        this.d = yxbVar;
        this.e = str;
        this.f = runnable;
    }
}
