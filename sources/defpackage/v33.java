package defpackage;

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class v33 implements ScaleGestureDetector.OnScaleGestureListener {
    public final byte a;
    public final Object b;

    public v33(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        float f;
        um4 um4Var = (um4) this.b;
        WindowManager.LayoutParams layoutParams = um4Var.f;
        int i = (int) (um4Var.i() * um4Var.C);
        layoutParams.width = i;
        um4Var.A = i;
        lg8 lg8Var = um4Var.b;
        int U = lg8Var.U();
        int q0 = lg8Var.q0();
        if (U > 0 && q0 > 0) {
            f = q0 / U;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (um4.j(f) * f)) * um4Var.C);
        layoutParams.height = j;
        um4Var.B = j;
        um4Var.v();
        um4Var.a.b.d();
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        int i;
        float f;
        int i2;
        float n;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                k43 k43Var = ((w33) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = k43Var.a;
                ImageView imageView = k43Var.b;
                if (k43Var.G) {
                    return true;
                }
                float f2 = k43Var.M.e;
                if (f2 * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f2;
                }
                if (!k43Var.r) {
                    i = gl.m;
                } else {
                    i = 0;
                }
                k43Var.M.f(scaleFactor, k43Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), k43Var.M.a() * (me4.x((imageView.getHeight() - k43Var.E) - i, k43Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                k43Var.r(false);
                return true;
            default:
                um4 um4Var = (um4) obj;
                um4Var.C = bwe.a(scaleGestureDetector.getScaleFactor() * um4Var.C, 0.75f, um4Var.D);
                um4Var.A = (int) (um4Var.i() * um4Var.C);
                lg8 lg8Var = um4Var.b;
                int U = lg8Var.U();
                int q0 = lg8Var.q0();
                if (U > 0 && q0 > 0) {
                    f = q0 / U;
                } else {
                    f = 0.5625f;
                }
                um4Var.B = (int) (((int) (um4.j(f) * f)) * um4Var.C);
                gl.d3(new lm4(this, (byte) 1));
                if (scaleGestureDetector.getFocusX() >= gl.q.x / 2.0f) {
                    n = (i2 - um4Var.A) - um4.n();
                } else {
                    n = um4.n();
                }
                hsa hsaVar = um4Var.G;
                if (!hsaVar.f) {
                    hsaVar.b = um4Var.E;
                    hsaVar.c = true;
                    hsaVar.m.i = n;
                } else {
                    hsaVar.m.i = n;
                }
                hsaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = um4Var.B;
                float e = um4.e(focusY2 - (f3 / 2.0f), f3);
                hsa hsaVar2 = um4Var.H;
                if (!hsaVar2.f) {
                    hsaVar2.b = um4Var.F;
                    hsaVar2.c = true;
                    hsaVar2.m.i = e;
                } else {
                    hsaVar2.m.i = e;
                }
                hsaVar2.h();
                return true;
        }
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        float f;
        switch (this.a) {
            case 0:
                break;
            default:
                um4 um4Var = (um4) this.b;
                WindowManager.LayoutParams layoutParams = um4Var.f;
                lg8 lg8Var = um4Var.b;
                if (um4Var.u) {
                    um4Var.u = false;
                    um4Var.R = false;
                    lg8Var.T();
                    gl.r(um4Var.T);
                }
                um4Var.v = true;
                layoutParams.width = (int) (um4Var.i() * um4Var.D);
                int U = lg8Var.U();
                int q0 = lg8Var.q0();
                if (U > 0 && q0 > 0) {
                    f = q0 / U;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (um4.j(f) * f)) * um4Var.D);
                um4Var.v();
                break;
        }
        return true;
    }

    @Override
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            case 0:
                return;
            default:
                um4 um4Var = (um4) this.b;
                hk4 Q = hk4.Q(um4Var.d);
                ((SharedPreferences) Q.b).edit().putFloat("scale_factor", um4Var.C).apply();
                if (!um4Var.G.f && !um4Var.H.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                pm4 pm4Var = new pm4(this, arrayList);
                hsa hsaVar = um4Var.G;
                if (!hsaVar.f) {
                    arrayList.add(hsaVar);
                } else {
                    hsaVar.a(pm4Var);
                }
                hsa hsaVar2 = um4Var.H;
                if (!hsaVar2.f) {
                    arrayList.add(hsaVar2);
                    return;
                } else {
                    hsaVar2.a(pm4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
