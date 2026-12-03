package defpackage;

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class m53 implements ScaleGestureDetector.OnScaleGestureListener {
    public final byte a;
    public final Object b;

    public m53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        float f;
        ro4 ro4Var = (ro4) this.b;
        WindowManager.LayoutParams layoutParams = ro4Var.f;
        int i = (int) (ro4Var.i() * ro4Var.C);
        layoutParams.width = i;
        ro4Var.A = i;
        oj8 oj8Var = ro4Var.b;
        int S = oj8Var.S();
        int o0 = oj8Var.o0();
        if (S > 0 && o0 > 0) {
            f = o0 / S;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (ro4.j(f) * f)) * ro4Var.C);
        layoutParams.height = j;
        ro4Var.B = j;
        ro4Var.v();
        ro4Var.a.b.d();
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
                b63 b63Var = ((n53) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = b63Var.a;
                ImageView imageView = b63Var.b;
                if (b63Var.G) {
                    return true;
                }
                float f2 = b63Var.M.e;
                if (f2 * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f2;
                }
                if (!b63Var.r) {
                    i = pl.m;
                } else {
                    i = 0;
                }
                b63Var.M.f(scaleFactor, b63Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), b63Var.M.a() * (en4.w((imageView.getHeight() - b63Var.E) - i, b63Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                b63Var.r(false);
                return true;
            default:
                ro4 ro4Var = (ro4) obj;
                ro4Var.C = yze.a(scaleGestureDetector.getScaleFactor() * ro4Var.C, 0.75f, ro4Var.D);
                ro4Var.A = (int) (ro4Var.i() * ro4Var.C);
                oj8 oj8Var = ro4Var.b;
                int S = oj8Var.S();
                int o0 = oj8Var.o0();
                if (S > 0 && o0 > 0) {
                    f = o0 / S;
                } else {
                    f = 0.5625f;
                }
                ro4Var.B = (int) (((int) (ro4.j(f) * f)) * ro4Var.C);
                pl.e3(new vl4(this, (byte) 3));
                if (scaleGestureDetector.getFocusX() >= pl.q.x / 2.0f) {
                    n = (i2 - ro4Var.A) - ro4.n();
                } else {
                    n = ro4.n();
                }
                nva nvaVar = ro4Var.G;
                if (!nvaVar.f) {
                    nvaVar.b = ro4Var.E;
                    nvaVar.c = true;
                    nvaVar.m.i = n;
                } else {
                    nvaVar.m.i = n;
                }
                nvaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = ro4Var.B;
                float e = ro4.e(focusY2 - (f3 / 2.0f), f3);
                nva nvaVar2 = ro4Var.H;
                if (!nvaVar2.f) {
                    nvaVar2.b = ro4Var.F;
                    nvaVar2.c = true;
                    nvaVar2.m.i = e;
                } else {
                    nvaVar2.m.i = e;
                }
                nvaVar2.h();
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
                ro4 ro4Var = (ro4) this.b;
                WindowManager.LayoutParams layoutParams = ro4Var.f;
                oj8 oj8Var = ro4Var.b;
                if (ro4Var.u) {
                    ro4Var.u = false;
                    ro4Var.R = false;
                    oj8Var.R();
                    pl.r(ro4Var.T);
                }
                ro4Var.v = true;
                layoutParams.width = (int) (ro4Var.i() * ro4Var.D);
                int S = oj8Var.S();
                int o0 = oj8Var.o0();
                if (S > 0 && o0 > 0) {
                    f = o0 / S;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (ro4.j(f) * f)) * ro4Var.D);
                ro4Var.v();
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
                ro4 ro4Var = (ro4) this.b;
                ap3 F = ap3.F(ro4Var.d);
                ((SharedPreferences) F.b).edit().putFloat("scale_factor", ro4Var.C).apply();
                if (!ro4Var.G.f && !ro4Var.H.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                mo4 mo4Var = new mo4(this, arrayList);
                nva nvaVar = ro4Var.G;
                if (!nvaVar.f) {
                    arrayList.add(nvaVar);
                } else {
                    nvaVar.a(mo4Var);
                }
                nva nvaVar2 = ro4Var.H;
                if (!nvaVar2.f) {
                    arrayList.add(nvaVar2);
                    return;
                } else {
                    nvaVar2.a(mo4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
