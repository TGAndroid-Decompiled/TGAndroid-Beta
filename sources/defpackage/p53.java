package defpackage;

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class p53 implements ScaleGestureDetector.OnScaleGestureListener {
    public final byte a;
    public final Object b;

    public p53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        float f;
        ap4 ap4Var = (ap4) this.b;
        WindowManager.LayoutParams layoutParams = ap4Var.f;
        int i = (int) (ap4Var.i() * ap4Var.C);
        layoutParams.width = i;
        ap4Var.A = i;
        dl8 dl8Var = ap4Var.b;
        int Z = dl8Var.Z();
        int x0 = dl8Var.x0();
        if (Z > 0 && x0 > 0) {
            f = x0 / Z;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (ap4.j(f) * f)) * ap4Var.C);
        layoutParams.height = j;
        ap4Var.B = j;
        ap4Var.v();
        ap4Var.a.b.d();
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
                e63 e63Var = ((q53) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = e63Var.a;
                ImageView imageView = e63Var.b;
                if (e63Var.G) {
                    return true;
                }
                float f2 = e63Var.M.e;
                if (f2 * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f2;
                }
                if (!e63Var.r) {
                    i = ul.m;
                } else {
                    i = 0;
                }
                e63Var.M.f(scaleFactor, e63Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), e63Var.M.a() * (xg4.x((imageView.getHeight() - e63Var.E) - i, e63Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                e63Var.r(false);
                return true;
            default:
                ap4 ap4Var = (ap4) obj;
                ap4Var.C = t1f.a(scaleGestureDetector.getScaleFactor() * ap4Var.C, 0.75f, ap4Var.D);
                ap4Var.A = (int) (ap4Var.i() * ap4Var.C);
                dl8 dl8Var = ap4Var.b;
                int Z = dl8Var.Z();
                int x0 = dl8Var.x0();
                if (Z > 0 && x0 > 0) {
                    f = x0 / Z;
                } else {
                    f = 0.5625f;
                }
                ap4Var.B = (int) (((int) (ap4.j(f) * f)) * ap4Var.C);
                ul.e3(new sk4(this, (byte) 4));
                if (scaleGestureDetector.getFocusX() >= ul.q.x / 2.0f) {
                    n = (i2 - ap4Var.A) - ap4.n();
                } else {
                    n = ap4.n();
                }
                jxa jxaVar = ap4Var.G;
                if (!jxaVar.f) {
                    jxaVar.b = ap4Var.E;
                    jxaVar.c = true;
                    jxaVar.m.i = n;
                } else {
                    jxaVar.m.i = n;
                }
                jxaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = ap4Var.B;
                float e = ap4.e(focusY2 - (f3 / 2.0f), f3);
                jxa jxaVar2 = ap4Var.H;
                if (!jxaVar2.f) {
                    jxaVar2.b = ap4Var.F;
                    jxaVar2.c = true;
                    jxaVar2.m.i = e;
                } else {
                    jxaVar2.m.i = e;
                }
                jxaVar2.h();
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
                ap4 ap4Var = (ap4) this.b;
                WindowManager.LayoutParams layoutParams = ap4Var.f;
                dl8 dl8Var = ap4Var.b;
                if (ap4Var.u) {
                    ap4Var.u = false;
                    ap4Var.R = false;
                    dl8Var.Y();
                    ul.r(ap4Var.T);
                }
                ap4Var.v = true;
                layoutParams.width = (int) (ap4Var.i() * ap4Var.D);
                int Z = dl8Var.Z();
                int x0 = dl8Var.x0();
                if (Z > 0 && x0 > 0) {
                    f = x0 / Z;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (ap4.j(f) * f)) * ap4Var.D);
                ap4Var.v();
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
                ap4 ap4Var = (ap4) this.b;
                pm4 V = pm4.V(ap4Var.d);
                ((SharedPreferences) V.a).edit().putFloat("scale_factor", ap4Var.C).apply();
                if (!ap4Var.G.f && !ap4Var.H.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                vo4 vo4Var = new vo4(this, arrayList);
                jxa jxaVar = ap4Var.G;
                if (!jxaVar.f) {
                    arrayList.add(jxaVar);
                } else {
                    jxaVar.a(vo4Var);
                }
                jxa jxaVar2 = ap4Var.H;
                if (!jxaVar2.f) {
                    arrayList.add(jxaVar2);
                    return;
                } else {
                    jxaVar2.a(vo4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
