package defpackage;

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class t43 implements ScaleGestureDetector.OnScaleGestureListener {
    public final byte a;
    public final Object b;

    public t43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        float f;
        an4 an4Var = (an4) this.b;
        WindowManager.LayoutParams layoutParams = an4Var.f;
        int i = (int) (an4Var.i() * an4Var.C);
        layoutParams.width = i;
        an4Var.A = i;
        ug8 ug8Var = an4Var.b;
        int T = ug8Var.T();
        int o0 = ug8Var.o0();
        if (T > 0 && o0 > 0) {
            f = o0 / T;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (an4.j(f) * f)) * an4Var.C);
        layoutParams.height = j;
        an4Var.B = j;
        an4Var.v();
        an4Var.a.b.d();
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
                i53 i53Var = ((u43) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = i53Var.a;
                ImageView imageView = i53Var.b;
                if (i53Var.G) {
                    return true;
                }
                float f2 = i53Var.M.e;
                if (f2 * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f2;
                }
                if (!i53Var.r) {
                    i = hm.m;
                } else {
                    i = 0;
                }
                i53Var.M.f(scaleFactor, i53Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), i53Var.M.a() * (te4.x((imageView.getHeight() - i53Var.E) - i, i53Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                i53Var.r(false);
                return true;
            default:
                an4 an4Var = (an4) obj;
                an4Var.C = owe.a(scaleGestureDetector.getScaleFactor() * an4Var.C, 0.75f, an4Var.D);
                an4Var.A = (int) (an4Var.i() * an4Var.C);
                ug8 ug8Var = an4Var.b;
                int T = ug8Var.T();
                int o0 = ug8Var.o0();
                if (T > 0 && o0 > 0) {
                    f = o0 / T;
                } else {
                    f = 0.5625f;
                }
                an4Var.B = (int) (((int) (an4.j(f) * f)) * an4Var.C);
                hm.c3(new qi4(this, (byte) 4));
                if (scaleGestureDetector.getFocusX() >= hm.q.x / 2.0f) {
                    n = (i2 - an4Var.A) - an4.n();
                } else {
                    n = an4.n();
                }
                qsa qsaVar = an4Var.G;
                if (!qsaVar.f) {
                    qsaVar.b = an4Var.E;
                    qsaVar.c = true;
                    qsaVar.m.i = n;
                } else {
                    qsaVar.m.i = n;
                }
                qsaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = an4Var.B;
                float e = an4.e(focusY2 - (f3 / 2.0f), f3);
                qsa qsaVar2 = an4Var.H;
                if (!qsaVar2.f) {
                    qsaVar2.b = an4Var.F;
                    qsaVar2.c = true;
                    qsaVar2.m.i = e;
                } else {
                    qsaVar2.m.i = e;
                }
                qsaVar2.h();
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
                an4 an4Var = (an4) this.b;
                WindowManager.LayoutParams layoutParams = an4Var.f;
                ug8 ug8Var = an4Var.b;
                if (an4Var.u) {
                    an4Var.u = false;
                    an4Var.R = false;
                    ug8Var.S();
                    hm.r(an4Var.T);
                }
                an4Var.v = true;
                layoutParams.width = (int) (an4Var.i() * an4Var.D);
                int T = ug8Var.T();
                int o0 = ug8Var.o0();
                if (T > 0 && o0 > 0) {
                    f = o0 / T;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (an4.j(f) * f)) * an4Var.D);
                an4Var.v();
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
                an4 an4Var = (an4) this.b;
                ci4 K = ci4.K(an4Var.d);
                ((SharedPreferences) K.b).edit().putFloat("scale_factor", an4Var.C).apply();
                if (!an4Var.G.f && !an4Var.H.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                wm4 wm4Var = new wm4(this, arrayList);
                qsa qsaVar = an4Var.G;
                if (!qsaVar.f) {
                    arrayList.add(qsaVar);
                } else {
                    qsaVar.a(wm4Var);
                }
                qsa qsaVar2 = an4Var.H;
                if (!qsaVar2.f) {
                    arrayList.add(qsaVar2);
                    return;
                } else {
                    qsaVar2.a(wm4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
