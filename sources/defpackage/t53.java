package defpackage;

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class t53 implements ScaleGestureDetector.OnScaleGestureListener {
    public final byte a;
    public final Object b;

    public t53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        float f;
        ep4 ep4Var = (ep4) this.b;
        WindowManager.LayoutParams layoutParams = ep4Var.f;
        int i = (int) (ep4Var.i() * ep4Var.C);
        layoutParams.width = i;
        ep4Var.A = i;
        am8 am8Var = ep4Var.b;
        int X = am8Var.X();
        int v0 = am8Var.v0();
        if (X > 0 && v0 > 0) {
            f = v0 / X;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (ep4.j(f) * f)) * ep4Var.C);
        layoutParams.height = j;
        ep4Var.B = j;
        ep4Var.v();
        ep4Var.a.b.d();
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
                i63 i63Var = ((u53) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = i63Var.a;
                ImageView imageView = i63Var.b;
                if (i63Var.G) {
                    return true;
                }
                float f2 = i63Var.M.e;
                if (f2 * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f2;
                }
                if (!i63Var.r) {
                    i = am.m;
                } else {
                    i = 0;
                }
                i63Var.M.f(scaleFactor, i63Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), i63Var.M.a() * (ah4.x((imageView.getHeight() - i63Var.E) - i, i63Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                i63Var.r(false);
                return true;
            default:
                ep4 ep4Var = (ep4) obj;
                ep4Var.C = i2f.a(scaleGestureDetector.getScaleFactor() * ep4Var.C, 0.75f, ep4Var.D);
                ep4Var.A = (int) (ep4Var.i() * ep4Var.C);
                am8 am8Var = ep4Var.b;
                int X = am8Var.X();
                int v0 = am8Var.v0();
                if (X > 0 && v0 > 0) {
                    f = v0 / X;
                } else {
                    f = 0.5625f;
                }
                ep4Var.B = (int) (((int) (ep4.j(f) * f)) * ep4Var.C);
                am.f3(new wk4(this, (byte) 4));
                if (scaleGestureDetector.getFocusX() >= am.q.x / 2.0f) {
                    n = (i2 - ep4Var.A) - ep4.n();
                } else {
                    n = ep4.n();
                }
                zxa zxaVar = ep4Var.G;
                if (!zxaVar.f) {
                    zxaVar.b = ep4Var.E;
                    zxaVar.c = true;
                    zxaVar.m.i = n;
                } else {
                    zxaVar.m.i = n;
                }
                zxaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = ep4Var.B;
                float e = ep4.e(focusY2 - (f3 / 2.0f), f3);
                zxa zxaVar2 = ep4Var.H;
                if (!zxaVar2.f) {
                    zxaVar2.b = ep4Var.F;
                    zxaVar2.c = true;
                    zxaVar2.m.i = e;
                } else {
                    zxaVar2.m.i = e;
                }
                zxaVar2.h();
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
                ep4 ep4Var = (ep4) this.b;
                WindowManager.LayoutParams layoutParams = ep4Var.f;
                am8 am8Var = ep4Var.b;
                if (ep4Var.u) {
                    ep4Var.u = false;
                    ep4Var.R = false;
                    am8Var.W();
                    am.r(ep4Var.T);
                }
                ep4Var.v = true;
                layoutParams.width = (int) (ep4Var.i() * ep4Var.D);
                int X = am8Var.X();
                int v0 = am8Var.v0();
                if (X > 0 && v0 > 0) {
                    f = v0 / X;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (ep4.j(f) * f)) * ep4Var.D);
                ep4Var.v();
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
                ep4 ep4Var = (ep4) this.b;
                w64 J = w64.J(ep4Var.d);
                ((SharedPreferences) J.b).edit().putFloat("scale_factor", ep4Var.C).apply();
                if (!ep4Var.G.f && !ep4Var.H.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                zo4 zo4Var = new zo4(this, arrayList);
                zxa zxaVar = ep4Var.G;
                if (!zxaVar.f) {
                    arrayList.add(zxaVar);
                } else {
                    zxaVar.a(zo4Var);
                }
                zxa zxaVar2 = ep4Var.H;
                if (!zxaVar2.f) {
                    arrayList.add(zxaVar2);
                    return;
                } else {
                    zxaVar2.a(zo4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
