package defpackage;

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class v53 implements ScaleGestureDetector.OnScaleGestureListener {
    public final byte a;
    public final Object b;

    public v53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        float f;
        gp4 gp4Var = (gp4) this.b;
        WindowManager.LayoutParams layoutParams = gp4Var.f;
        int i = (int) (gp4Var.i() * gp4Var.C);
        layoutParams.width = i;
        gp4Var.A = i;
        km8 km8Var = gp4Var.b;
        int Z = km8Var.Z();
        int x0 = km8Var.x0();
        if (Z > 0 && x0 > 0) {
            f = x0 / Z;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (gp4.j(f) * f)) * gp4Var.C);
        layoutParams.height = j;
        gp4Var.B = j;
        gp4Var.v();
        gp4Var.a.b.d();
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
                k63 k63Var = ((w53) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = k63Var.a;
                ImageView imageView = k63Var.b;
                if (k63Var.G) {
                    return true;
                }
                float f2 = k63Var.M.e;
                if (f2 * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f2;
                }
                if (!k63Var.r) {
                    i = bm.m;
                } else {
                    i = 0;
                }
                k63Var.M.f(scaleFactor, k63Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), k63Var.M.a() * (bh4.x((imageView.getHeight() - k63Var.E) - i, k63Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                k63Var.r(false);
                return true;
            default:
                gp4 gp4Var = (gp4) obj;
                gp4Var.C = r2f.a(scaleGestureDetector.getScaleFactor() * gp4Var.C, 0.75f, gp4Var.D);
                gp4Var.A = (int) (gp4Var.i() * gp4Var.C);
                km8 km8Var = gp4Var.b;
                int Z = km8Var.Z();
                int x0 = km8Var.x0();
                if (Z > 0 && x0 > 0) {
                    f = x0 / Z;
                } else {
                    f = 0.5625f;
                }
                gp4Var.B = (int) (((int) (gp4.j(f) * f)) * gp4Var.C);
                bm.f3(new ok4(this, (byte) 6));
                if (scaleGestureDetector.getFocusX() >= bm.q.x / 2.0f) {
                    n = (i2 - gp4Var.A) - gp4.n();
                } else {
                    n = gp4.n();
                }
                fya fyaVar = gp4Var.G;
                if (!fyaVar.f) {
                    fyaVar.b = gp4Var.E;
                    fyaVar.c = true;
                    fyaVar.m.i = n;
                } else {
                    fyaVar.m.i = n;
                }
                fyaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = gp4Var.B;
                float e = gp4.e(focusY2 - (f3 / 2.0f), f3);
                fya fyaVar2 = gp4Var.H;
                if (!fyaVar2.f) {
                    fyaVar2.b = gp4Var.F;
                    fyaVar2.c = true;
                    fyaVar2.m.i = e;
                } else {
                    fyaVar2.m.i = e;
                }
                fyaVar2.h();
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
                gp4 gp4Var = (gp4) this.b;
                WindowManager.LayoutParams layoutParams = gp4Var.f;
                km8 km8Var = gp4Var.b;
                if (gp4Var.u) {
                    gp4Var.u = false;
                    gp4Var.R = false;
                    km8Var.Y();
                    bm.r(gp4Var.T);
                }
                gp4Var.v = true;
                layoutParams.width = (int) (gp4Var.i() * gp4Var.D);
                int Z = km8Var.Z();
                int x0 = km8Var.x0();
                if (Z > 0 && x0 > 0) {
                    f = x0 / Z;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (gp4.j(f) * f)) * gp4Var.D);
                gp4Var.v();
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
                gp4 gp4Var = (gp4) this.b;
                tm4 P = tm4.P(gp4Var.d);
                ((SharedPreferences) P.b).edit().putFloat("scale_factor", gp4Var.C).apply();
                if (!gp4Var.G.f && !gp4Var.H.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                bp4 bp4Var = new bp4(this, arrayList);
                fya fyaVar = gp4Var.G;
                if (!fyaVar.f) {
                    arrayList.add(fyaVar);
                } else {
                    fyaVar.a(bp4Var);
                }
                fya fyaVar2 = gp4Var.H;
                if (!fyaVar2.f) {
                    arrayList.add(fyaVar2);
                    return;
                } else {
                    fyaVar2.a(bp4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
