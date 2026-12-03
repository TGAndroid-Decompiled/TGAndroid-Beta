package defpackage;

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class l53 implements ScaleGestureDetector.OnScaleGestureListener {
    public final byte a;
    public final Object b;

    public l53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        float f;
        po4 po4Var = (po4) this.b;
        WindowManager.LayoutParams layoutParams = po4Var.f;
        int i = (int) (po4Var.i() * po4Var.C);
        layoutParams.width = i;
        po4Var.A = i;
        nj8 nj8Var = po4Var.b;
        int S = nj8Var.S();
        int o0 = nj8Var.o0();
        if (S > 0 && o0 > 0) {
            f = o0 / S;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (po4.j(f) * f)) * po4Var.C);
        layoutParams.height = j;
        po4Var.B = j;
        po4Var.v();
        po4Var.a.b.d();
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
                a63 a63Var = ((m53) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = a63Var.a;
                ImageView imageView = a63Var.b;
                if (a63Var.G) {
                    return true;
                }
                float f2 = a63Var.M.e;
                if (f2 * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f2;
                }
                if (!a63Var.r) {
                    i = ol.m;
                } else {
                    i = 0;
                }
                a63Var.M.f(scaleFactor, a63Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), a63Var.M.a() * (ig4.x((imageView.getHeight() - a63Var.E) - i, a63Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                a63Var.r(false);
                return true;
            default:
                po4 po4Var = (po4) obj;
                po4Var.C = yze.a(scaleGestureDetector.getScaleFactor() * po4Var.C, 0.75f, po4Var.D);
                po4Var.A = (int) (po4Var.i() * po4Var.C);
                nj8 nj8Var = po4Var.b;
                int S = nj8Var.S();
                int o0 = nj8Var.o0();
                if (S > 0 && o0 > 0) {
                    f = o0 / S;
                } else {
                    f = 0.5625f;
                }
                po4Var.B = (int) (((int) (po4.j(f) * f)) * po4Var.C);
                ol.d3(new ul4(this, (byte) 3));
                if (scaleGestureDetector.getFocusX() >= ol.q.x / 2.0f) {
                    n = (i2 - po4Var.A) - po4.n();
                } else {
                    n = po4.n();
                }
                mva mvaVar = po4Var.G;
                if (!mvaVar.f) {
                    mvaVar.b = po4Var.E;
                    mvaVar.c = true;
                    mvaVar.m.i = n;
                } else {
                    mvaVar.m.i = n;
                }
                mvaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = po4Var.B;
                float e = po4.e(focusY2 - (f3 / 2.0f), f3);
                mva mvaVar2 = po4Var.H;
                if (!mvaVar2.f) {
                    mvaVar2.b = po4Var.F;
                    mvaVar2.c = true;
                    mvaVar2.m.i = e;
                } else {
                    mvaVar2.m.i = e;
                }
                mvaVar2.h();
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
                po4 po4Var = (po4) this.b;
                WindowManager.LayoutParams layoutParams = po4Var.f;
                nj8 nj8Var = po4Var.b;
                if (po4Var.u) {
                    po4Var.u = false;
                    po4Var.R = false;
                    nj8Var.R();
                    ol.r(po4Var.T);
                }
                po4Var.v = true;
                layoutParams.width = (int) (po4Var.i() * po4Var.D);
                int S = nj8Var.S();
                int o0 = nj8Var.o0();
                if (S > 0 && o0 > 0) {
                    f = o0 / S;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (po4.j(f) * f)) * po4Var.D);
                po4Var.v();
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
                po4 po4Var = (po4) this.b;
                zo3 F = zo3.F(po4Var.d);
                ((SharedPreferences) F.b).edit().putFloat("scale_factor", po4Var.C).apply();
                if (!po4Var.G.f && !po4Var.H.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ko4 ko4Var = new ko4(this, arrayList);
                mva mvaVar = po4Var.G;
                if (!mvaVar.f) {
                    arrayList.add(mvaVar);
                } else {
                    mvaVar.a(ko4Var);
                }
                mva mvaVar2 = po4Var.H;
                if (!mvaVar2.f) {
                    arrayList.add(mvaVar2);
                    return;
                } else {
                    mvaVar2.a(ko4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
