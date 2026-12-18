package defpackage;

import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class k73 implements ScaleGestureDetector.OnScaleGestureListener {
    public final byte a;
    public final Object b;

    public k73(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        float f;
        nt4 nt4Var = (nt4) this.b;
        WindowManager.LayoutParams layoutParams = nt4Var.g;
        int i = (int) (nt4Var.i() * nt4Var.D);
        layoutParams.width = i;
        nt4Var.B = i;
        wt8 wt8Var = nt4Var.b;
        int V = wt8Var.V();
        int i0 = wt8Var.i0();
        if (V > 0 && i0 > 0) {
            f = i0 / V;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (nt4.j(f) * f)) * nt4Var.D);
        layoutParams.height = j;
        nt4Var.C = j;
        nt4Var.v();
        nt4Var.a.b.d();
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
                z73 z73Var = ((l73) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = z73Var.a;
                ImageView imageView = z73Var.b;
                if (z73Var.J) {
                    return true;
                }
                float f2 = z73Var.P.e;
                if (f2 * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f2;
                }
                if (!z73Var.r) {
                    i = cm.m;
                } else {
                    i = 0;
                }
                z73Var.P.f(scaleFactor, z73Var.P.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), z73Var.P.a() * (nk4.y((imageView.getHeight() - z73Var.H) - i, z73Var.I, 2.0f, focusY) / cropAreaView.getCropHeight()));
                z73Var.r(false);
                return true;
            default:
                nt4 nt4Var = (nt4) obj;
                nt4Var.D = dff.a(scaleGestureDetector.getScaleFactor() * nt4Var.D, 0.75f, nt4Var.E);
                nt4Var.B = (int) (nt4Var.i() * nt4Var.D);
                wt8 wt8Var = nt4Var.b;
                int V = wt8Var.V();
                int i0 = wt8Var.i0();
                if (V > 0 && i0 > 0) {
                    f = i0 / V;
                } else {
                    f = 0.5625f;
                }
                nt4Var.C = (int) (((int) (nt4.j(f) * f)) * nt4Var.D);
                cm.f3(new cp4(this, (byte) 4));
                if (scaleGestureDetector.getFocusX() >= cm.q.x / 2.0f) {
                    n = (i2 - nt4Var.B) - nt4.n();
                } else {
                    n = nt4.n();
                }
                j7b j7bVar = nt4Var.H;
                if (!j7bVar.f) {
                    j7bVar.b = nt4Var.F;
                    j7bVar.c = true;
                    j7bVar.m.i = n;
                } else {
                    j7bVar.m.i = n;
                }
                j7bVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = nt4Var.C;
                float e = nt4.e(focusY2 - (f3 / 2.0f), f3);
                j7b j7bVar2 = nt4Var.I;
                if (!j7bVar2.f) {
                    j7bVar2.b = nt4Var.G;
                    j7bVar2.c = true;
                    j7bVar2.m.i = e;
                } else {
                    j7bVar2.m.i = e;
                }
                j7bVar2.h();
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
                nt4 nt4Var = (nt4) this.b;
                WindowManager.LayoutParams layoutParams = nt4Var.g;
                wt8 wt8Var = nt4Var.b;
                if (nt4Var.v) {
                    nt4Var.v = false;
                    nt4Var.S = false;
                    wt8Var.T();
                    cm.r(nt4Var.U);
                }
                nt4Var.w = true;
                layoutParams.width = (int) (nt4Var.i() * nt4Var.E);
                int V = wt8Var.V();
                int i0 = wt8Var.i0();
                if (V > 0 && i0 > 0) {
                    f = i0 / V;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (nt4.j(f) * f)) * nt4Var.E);
                nt4Var.v();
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
                nt4 nt4Var = (nt4) this.b;
                kt4 b = kt4.b(nt4Var.d);
                b.a.edit().putFloat("scale_factor", nt4Var.D).apply();
                if (!nt4Var.H.f && !nt4Var.I.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                it4 it4Var = new it4(this, arrayList);
                j7b j7bVar = nt4Var.H;
                if (!j7bVar.f) {
                    arrayList.add(j7bVar);
                } else {
                    j7bVar.a(it4Var);
                }
                j7b j7bVar2 = nt4Var.I;
                if (!j7bVar2.f) {
                    arrayList.add(j7bVar2);
                    return;
                } else {
                    j7bVar2.a(it4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
