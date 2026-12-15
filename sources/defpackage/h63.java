package defpackage;

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class h63 implements ScaleGestureDetector.OnScaleGestureListener {
    public final byte a;
    public final Object b;

    public h63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        float f;
        tp4 tp4Var = (tp4) this.b;
        WindowManager.LayoutParams layoutParams = tp4Var.f;
        int i = (int) (tp4Var.i() * tp4Var.C);
        layoutParams.width = i;
        tp4Var.A = i;
        dn8 dn8Var = tp4Var.b;
        int U0 = dn8Var.U0();
        int R1 = dn8Var.R1();
        if (U0 > 0 && R1 > 0) {
            f = R1 / U0;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (tp4.j(f) * f)) * tp4Var.C);
        layoutParams.height = j;
        tp4Var.B = j;
        tp4Var.v();
        tp4Var.a.b.d();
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
                w63 w63Var = ((i63) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = w63Var.a;
                ImageView imageView = w63Var.b;
                if (w63Var.G) {
                    return true;
                }
                float f2 = w63Var.M.e;
                if (f2 * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f2;
                }
                if (!w63Var.r) {
                    i = bm.m;
                } else {
                    i = 0;
                }
                w63Var.M.f(scaleFactor, w63Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), w63Var.M.a() * (io4.w((imageView.getHeight() - w63Var.E) - i, w63Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                w63Var.r(false);
                return true;
            default:
                tp4 tp4Var = (tp4) obj;
                tp4Var.C = m4f.a(scaleGestureDetector.getScaleFactor() * tp4Var.C, 0.75f, tp4Var.D);
                tp4Var.A = (int) (tp4Var.i() * tp4Var.C);
                dn8 dn8Var = tp4Var.b;
                int U0 = dn8Var.U0();
                int R1 = dn8Var.R1();
                if (U0 > 0 && R1 > 0) {
                    f = R1 / U0;
                } else {
                    f = 0.5625f;
                }
                tp4Var.B = (int) (((int) (tp4.j(f) * f)) * tp4Var.C);
                bm.f3(new kl4(this, (byte) 4));
                if (scaleGestureDetector.getFocusX() >= bm.q.x / 2.0f) {
                    n = (i2 - tp4Var.A) - tp4.n();
                } else {
                    n = tp4.n();
                }
                mza mzaVar = tp4Var.G;
                if (!mzaVar.f) {
                    mzaVar.b = tp4Var.E;
                    mzaVar.c = true;
                    mzaVar.m.i = n;
                } else {
                    mzaVar.m.i = n;
                }
                mzaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = tp4Var.B;
                float e = tp4.e(focusY2 - (f3 / 2.0f), f3);
                mza mzaVar2 = tp4Var.H;
                if (!mzaVar2.f) {
                    mzaVar2.b = tp4Var.F;
                    mzaVar2.c = true;
                    mzaVar2.m.i = e;
                } else {
                    mzaVar2.m.i = e;
                }
                mzaVar2.h();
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
                tp4 tp4Var = (tp4) this.b;
                WindowManager.LayoutParams layoutParams = tp4Var.f;
                dn8 dn8Var = tp4Var.b;
                if (tp4Var.u) {
                    tp4Var.u = false;
                    tp4Var.R = false;
                    dn8Var.P0();
                    bm.r(tp4Var.T);
                }
                tp4Var.v = true;
                layoutParams.width = (int) (tp4Var.i() * tp4Var.D);
                int U0 = dn8Var.U0();
                int R1 = dn8Var.R1();
                if (U0 > 0 && R1 > 0) {
                    f = R1 / U0;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (tp4.j(f) * f)) * tp4Var.D);
                tp4Var.v();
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
                tp4 tp4Var = (tp4) this.b;
                pd3 z = pd3.z(tp4Var.d);
                ((SharedPreferences) z.b).edit().putFloat("scale_factor", tp4Var.C).apply();
                if (!tp4Var.G.f && !tp4Var.H.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                pp4 pp4Var = new pp4(this, arrayList);
                mza mzaVar = tp4Var.G;
                if (!mzaVar.f) {
                    arrayList.add(mzaVar);
                } else {
                    mzaVar.a(pp4Var);
                }
                mza mzaVar2 = tp4Var.H;
                if (!mzaVar2.f) {
                    arrayList.add(mzaVar2);
                    return;
                } else {
                    mzaVar2.a(pp4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
