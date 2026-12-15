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
        up4 up4Var = (up4) this.b;
        WindowManager.LayoutParams layoutParams = up4Var.f;
        int i = (int) (up4Var.i() * up4Var.C);
        layoutParams.width = i;
        up4Var.A = i;
        gn8 gn8Var = up4Var.b;
        int U0 = gn8Var.U0();
        int R1 = gn8Var.R1();
        if (U0 > 0 && R1 > 0) {
            f = R1 / U0;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (up4.j(f) * f)) * up4Var.C);
        layoutParams.height = j;
        up4Var.B = j;
        up4Var.v();
        up4Var.a.b.d();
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
                w63Var.M.f(scaleFactor, w63Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), w63Var.M.a() * (jo4.w((imageView.getHeight() - w63Var.E) - i, w63Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                w63Var.r(false);
                return true;
            default:
                up4 up4Var = (up4) obj;
                up4Var.C = q4f.a(scaleGestureDetector.getScaleFactor() * up4Var.C, 0.75f, up4Var.D);
                up4Var.A = (int) (up4Var.i() * up4Var.C);
                gn8 gn8Var = up4Var.b;
                int U0 = gn8Var.U0();
                int R1 = gn8Var.R1();
                if (U0 > 0 && R1 > 0) {
                    f = R1 / U0;
                } else {
                    f = 0.5625f;
                }
                up4Var.B = (int) (((int) (up4.j(f) * f)) * up4Var.C);
                bm.f3(new ll4(this, (byte) 4));
                if (scaleGestureDetector.getFocusX() >= bm.q.x / 2.0f) {
                    n = (i2 - up4Var.A) - up4.n();
                } else {
                    n = up4.n();
                }
                pza pzaVar = up4Var.G;
                if (!pzaVar.f) {
                    pzaVar.b = up4Var.E;
                    pzaVar.c = true;
                    pzaVar.m.i = n;
                } else {
                    pzaVar.m.i = n;
                }
                pzaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = up4Var.B;
                float e = up4.e(focusY2 - (f3 / 2.0f), f3);
                pza pzaVar2 = up4Var.H;
                if (!pzaVar2.f) {
                    pzaVar2.b = up4Var.F;
                    pzaVar2.c = true;
                    pzaVar2.m.i = e;
                } else {
                    pzaVar2.m.i = e;
                }
                pzaVar2.h();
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
                up4 up4Var = (up4) this.b;
                WindowManager.LayoutParams layoutParams = up4Var.f;
                gn8 gn8Var = up4Var.b;
                if (up4Var.u) {
                    up4Var.u = false;
                    up4Var.R = false;
                    gn8Var.P0();
                    bm.r(up4Var.T);
                }
                up4Var.v = true;
                layoutParams.width = (int) (up4Var.i() * up4Var.D);
                int U0 = gn8Var.U0();
                int R1 = gn8Var.R1();
                if (U0 > 0 && R1 > 0) {
                    f = R1 / U0;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (up4.j(f) * f)) * up4Var.D);
                up4Var.v();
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
                up4 up4Var = (up4) this.b;
                pd3 z = pd3.z(up4Var.d);
                ((SharedPreferences) z.b).edit().putFloat("scale_factor", up4Var.C).apply();
                if (!up4Var.G.f && !up4Var.H.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                qp4 qp4Var = new qp4(this, arrayList);
                pza pzaVar = up4Var.G;
                if (!pzaVar.f) {
                    arrayList.add(pzaVar);
                } else {
                    pzaVar.a(qp4Var);
                }
                pza pzaVar2 = up4Var.H;
                if (!pzaVar2.f) {
                    arrayList.add(pzaVar2);
                    return;
                } else {
                    pzaVar2.a(qp4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
