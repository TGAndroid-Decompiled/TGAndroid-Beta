package defpackage;

import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class j53 implements ScaleGestureDetector.OnScaleGestureListener {
    public final byte a;
    public final Object b;

    public j53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        float f;
        oq4 oq4Var = (oq4) this.b;
        WindowManager.LayoutParams layoutParams = oq4Var.g;
        int i = (int) (oq4Var.i() * oq4Var.D);
        layoutParams.width = i;
        oq4Var.B = i;
        um8 um8Var = oq4Var.b;
        int L = um8Var.L();
        int Z = um8Var.Z();
        if (L > 0 && Z > 0) {
            f = Z / L;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (oq4.j(f) * f)) * oq4Var.D);
        layoutParams.height = j;
        oq4Var.C = j;
        oq4Var.v();
        oq4Var.a.b.d();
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
                y53 y53Var = ((k53) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = y53Var.a;
                ImageView imageView = y53Var.b;
                if (y53Var.J) {
                    return true;
                }
                float f2 = y53Var.P.e;
                if (f2 * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f2;
                }
                if (!y53Var.r) {
                    i = nm.m;
                } else {
                    i = 0;
                }
                y53Var.P.f(scaleFactor, y53Var.P.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), y53Var.P.a() * (rh4.y((imageView.getHeight() - y53Var.H) - i, y53Var.I, 2.0f, focusY) / cropAreaView.getCropHeight()));
                y53Var.r(false);
                return true;
            default:
                oq4 oq4Var = (oq4) obj;
                oq4Var.D = trh.a(scaleGestureDetector.getScaleFactor() * oq4Var.D, 0.75f, oq4Var.E);
                oq4Var.B = (int) (oq4Var.i() * oq4Var.D);
                um8 um8Var = oq4Var.b;
                int L = um8Var.L();
                int Z = um8Var.Z();
                if (L > 0 && Z > 0) {
                    f = Z / L;
                } else {
                    f = 0.5625f;
                }
                oq4Var.C = (int) (((int) (oq4.j(f) * f)) * oq4Var.D);
                nm.h3(new zk4(this, (byte) 9));
                if (scaleGestureDetector.getFocusX() >= nm.q.x / 2.0f) {
                    n = (i2 - oq4Var.B) - oq4.n();
                } else {
                    n = oq4.n();
                }
                xxa xxaVar = oq4Var.H;
                if (!xxaVar.f) {
                    xxaVar.b = oq4Var.F;
                    xxaVar.c = true;
                    xxaVar.m.i = n;
                } else {
                    xxaVar.m.i = n;
                }
                xxaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = oq4Var.C;
                float e = oq4.e(focusY2 - (f3 / 2.0f), f3);
                xxa xxaVar2 = oq4Var.I;
                if (!xxaVar2.f) {
                    xxaVar2.b = oq4Var.G;
                    xxaVar2.c = true;
                    xxaVar2.m.i = e;
                } else {
                    xxaVar2.m.i = e;
                }
                xxaVar2.h();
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
                oq4 oq4Var = (oq4) this.b;
                WindowManager.LayoutParams layoutParams = oq4Var.g;
                um8 um8Var = oq4Var.b;
                if (oq4Var.v) {
                    oq4Var.v = false;
                    oq4Var.S = false;
                    um8Var.K();
                    nm.r(oq4Var.U);
                }
                oq4Var.w = true;
                layoutParams.width = (int) (oq4Var.i() * oq4Var.E);
                int L = um8Var.L();
                int Z = um8Var.Z();
                if (L > 0 && Z > 0) {
                    f = Z / L;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (oq4.j(f) * f)) * oq4Var.E);
                oq4Var.v();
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
                oq4 oq4Var = (oq4) this.b;
                lq4 c = lq4.c(oq4Var.d);
                c.a.edit().putFloat("scale_factor", oq4Var.D).apply();
                if (!oq4Var.H.f && !oq4Var.I.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                jq4 jq4Var = new jq4(this, arrayList);
                xxa xxaVar = oq4Var.H;
                if (!xxaVar.f) {
                    arrayList.add(xxaVar);
                } else {
                    xxaVar.a(jq4Var);
                }
                xxa xxaVar2 = oq4Var.I;
                if (!xxaVar2.f) {
                    arrayList.add(xxaVar2);
                    return;
                } else {
                    xxaVar2.a(jq4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
