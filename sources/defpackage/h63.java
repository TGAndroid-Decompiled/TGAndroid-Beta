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
        rp4 rp4Var = (rp4) this.b;
        WindowManager.LayoutParams layoutParams = rp4Var.f;
        int i = (int) (rp4Var.i() * rp4Var.C);
        layoutParams.width = i;
        rp4Var.A = i;
        an8 an8Var = rp4Var.b;
        int U0 = an8Var.U0();
        int R1 = an8Var.R1();
        if (U0 > 0 && R1 > 0) {
            f = R1 / U0;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (rp4.j(f) * f)) * rp4Var.C);
        layoutParams.height = j;
        rp4Var.B = j;
        rp4Var.v();
        rp4Var.a.b.d();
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
                w63Var.M.f(scaleFactor, w63Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), w63Var.M.a() * (go4.w((imageView.getHeight() - w63Var.E) - i, w63Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                w63Var.r(false);
                return true;
            default:
                rp4 rp4Var = (rp4) obj;
                rp4Var.C = c4f.a(scaleGestureDetector.getScaleFactor() * rp4Var.C, 0.75f, rp4Var.D);
                rp4Var.A = (int) (rp4Var.i() * rp4Var.C);
                an8 an8Var = rp4Var.b;
                int U0 = an8Var.U0();
                int R1 = an8Var.R1();
                if (U0 > 0 && R1 > 0) {
                    f = R1 / U0;
                } else {
                    f = 0.5625f;
                }
                rp4Var.B = (int) (((int) (rp4.j(f) * f)) * rp4Var.C);
                bm.f3(new il4(this, (byte) 4));
                if (scaleGestureDetector.getFocusX() >= bm.q.x / 2.0f) {
                    n = (i2 - rp4Var.A) - rp4.n();
                } else {
                    n = rp4.n();
                }
                jza jzaVar = rp4Var.G;
                if (!jzaVar.f) {
                    jzaVar.b = rp4Var.E;
                    jzaVar.c = true;
                    jzaVar.m.i = n;
                } else {
                    jzaVar.m.i = n;
                }
                jzaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = rp4Var.B;
                float e = rp4.e(focusY2 - (f3 / 2.0f), f3);
                jza jzaVar2 = rp4Var.H;
                if (!jzaVar2.f) {
                    jzaVar2.b = rp4Var.F;
                    jzaVar2.c = true;
                    jzaVar2.m.i = e;
                } else {
                    jzaVar2.m.i = e;
                }
                jzaVar2.h();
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
                rp4 rp4Var = (rp4) this.b;
                WindowManager.LayoutParams layoutParams = rp4Var.f;
                an8 an8Var = rp4Var.b;
                if (rp4Var.u) {
                    rp4Var.u = false;
                    rp4Var.R = false;
                    an8Var.P0();
                    bm.r(rp4Var.T);
                }
                rp4Var.v = true;
                layoutParams.width = (int) (rp4Var.i() * rp4Var.D);
                int U0 = an8Var.U0();
                int R1 = an8Var.R1();
                if (U0 > 0 && R1 > 0) {
                    f = R1 / U0;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (rp4.j(f) * f)) * rp4Var.D);
                rp4Var.v();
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
                rp4 rp4Var = (rp4) this.b;
                pd3 z = pd3.z(rp4Var.d);
                ((SharedPreferences) z.b).edit().putFloat("scale_factor", rp4Var.C).apply();
                if (!rp4Var.G.f && !rp4Var.H.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                np4 np4Var = new np4(this, arrayList);
                jza jzaVar = rp4Var.G;
                if (!jzaVar.f) {
                    arrayList.add(jzaVar);
                } else {
                    jzaVar.a(np4Var);
                }
                jza jzaVar2 = rp4Var.H;
                if (!jzaVar2.f) {
                    arrayList.add(jzaVar2);
                    return;
                } else {
                    jzaVar2.a(np4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
