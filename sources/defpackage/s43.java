package defpackage;

import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class s43 implements ScaleGestureDetector.OnScaleGestureListener {
    public final byte a;
    public final Object b;

    public s43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        float f;
        xn4 xn4Var = (xn4) this.b;
        WindowManager.LayoutParams layoutParams = xn4Var.f;
        int i = (int) (xn4Var.i() * xn4Var.C);
        layoutParams.width = i;
        xn4Var.A = i;
        xi8 xi8Var = xn4Var.b;
        int R = xi8Var.R();
        int n0 = xi8Var.n0();
        if (R > 0 && n0 > 0) {
            f = n0 / R;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (xn4.j(f) * f)) * xn4Var.C);
        layoutParams.height = j;
        xn4Var.B = j;
        xn4Var.v();
        xn4Var.a.b.d();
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
                h53 h53Var = ((t43) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = h53Var.a;
                ImageView imageView = h53Var.b;
                if (h53Var.G) {
                    return true;
                }
                float f2 = h53Var.M.e;
                if (f2 * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f2;
                }
                if (!h53Var.r) {
                    i = gl.m;
                } else {
                    i = 0;
                }
                h53Var.M.f(scaleFactor, h53Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), h53Var.M.a() * (of4.y((imageView.getHeight() - h53Var.E) - i, h53Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                h53Var.r(false);
                return true;
            default:
                xn4 xn4Var = (xn4) obj;
                xn4Var.C = aze.a(scaleGestureDetector.getScaleFactor() * xn4Var.C, 0.75f, xn4Var.D);
                xn4Var.A = (int) (xn4Var.i() * xn4Var.C);
                xi8 xi8Var = xn4Var.b;
                int R = xi8Var.R();
                int n0 = xi8Var.n0();
                if (R > 0 && n0 > 0) {
                    f = n0 / R;
                } else {
                    f = 0.5625f;
                }
                xn4Var.B = (int) (((int) (xn4.j(f) * f)) * xn4Var.C);
                gl.d3(new ql4(this, (byte) 2));
                if (scaleGestureDetector.getFocusX() >= gl.q.x / 2.0f) {
                    n = (i2 - xn4Var.A) - xn4.n();
                } else {
                    n = xn4.n();
                }
                tua tuaVar = xn4Var.G;
                if (!tuaVar.f) {
                    tuaVar.b = xn4Var.E;
                    tuaVar.c = true;
                    tuaVar.m.i = n;
                } else {
                    tuaVar.m.i = n;
                }
                tuaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = xn4Var.B;
                float e = xn4.e(focusY2 - (f3 / 2.0f), f3);
                tua tuaVar2 = xn4Var.H;
                if (!tuaVar2.f) {
                    tuaVar2.b = xn4Var.F;
                    tuaVar2.c = true;
                    tuaVar2.m.i = e;
                } else {
                    tuaVar2.m.i = e;
                }
                tuaVar2.h();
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
                xn4 xn4Var = (xn4) this.b;
                WindowManager.LayoutParams layoutParams = xn4Var.f;
                xi8 xi8Var = xn4Var.b;
                if (xn4Var.u) {
                    xn4Var.u = false;
                    xn4Var.R = false;
                    xi8Var.Q();
                    gl.r(xn4Var.T);
                }
                xn4Var.v = true;
                layoutParams.width = (int) (xn4Var.i() * xn4Var.D);
                int R = xi8Var.R();
                int n0 = xi8Var.n0();
                if (R > 0 && n0 > 0) {
                    f = n0 / R;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (xn4.j(f) * f)) * xn4Var.D);
                xn4Var.v();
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
                xn4 xn4Var = (xn4) this.b;
                tn4 b = tn4.b(xn4Var.d);
                b.a.edit().putFloat("scale_factor", xn4Var.C).apply();
                if (!xn4Var.G.f && !xn4Var.H.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                rn4 rn4Var = new rn4(this, arrayList);
                tua tuaVar = xn4Var.G;
                if (!tuaVar.f) {
                    arrayList.add(tuaVar);
                } else {
                    tuaVar.a(rn4Var);
                }
                tua tuaVar2 = xn4Var.H;
                if (!tuaVar2.f) {
                    arrayList.add(tuaVar2);
                    return;
                } else {
                    tuaVar2.a(rn4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
