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
        qo4 qo4Var = (qo4) this.b;
        WindowManager.LayoutParams layoutParams = qo4Var.f;
        int i = (int) (qo4Var.i() * qo4Var.C);
        layoutParams.width = i;
        qo4Var.A = i;
        oj8 oj8Var = qo4Var.b;
        int S = oj8Var.S();
        int o0 = oj8Var.o0();
        if (S > 0 && o0 > 0) {
            f = o0 / S;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (qo4.j(f) * f)) * qo4Var.C);
        layoutParams.height = j;
        qo4Var.B = j;
        qo4Var.v();
        qo4Var.a.b.d();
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
                a63Var.M.f(scaleFactor, a63Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), a63Var.M.a() * (jg4.x((imageView.getHeight() - a63Var.E) - i, a63Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                a63Var.r(false);
                return true;
            default:
                qo4 qo4Var = (qo4) obj;
                qo4Var.C = zze.a(scaleGestureDetector.getScaleFactor() * qo4Var.C, 0.75f, qo4Var.D);
                qo4Var.A = (int) (qo4Var.i() * qo4Var.C);
                oj8 oj8Var = qo4Var.b;
                int S = oj8Var.S();
                int o0 = oj8Var.o0();
                if (S > 0 && o0 > 0) {
                    f = o0 / S;
                } else {
                    f = 0.5625f;
                }
                qo4Var.B = (int) (((int) (qo4.j(f) * f)) * qo4Var.C);
                ol.d3(new vl4(this, (byte) 3));
                if (scaleGestureDetector.getFocusX() >= ol.q.x / 2.0f) {
                    n = (i2 - qo4Var.A) - qo4.n();
                } else {
                    n = qo4.n();
                }
                nva nvaVar = qo4Var.G;
                if (!nvaVar.f) {
                    nvaVar.b = qo4Var.E;
                    nvaVar.c = true;
                    nvaVar.m.i = n;
                } else {
                    nvaVar.m.i = n;
                }
                nvaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = qo4Var.B;
                float e = qo4.e(focusY2 - (f3 / 2.0f), f3);
                nva nvaVar2 = qo4Var.H;
                if (!nvaVar2.f) {
                    nvaVar2.b = qo4Var.F;
                    nvaVar2.c = true;
                    nvaVar2.m.i = e;
                } else {
                    nvaVar2.m.i = e;
                }
                nvaVar2.h();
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
                qo4 qo4Var = (qo4) this.b;
                WindowManager.LayoutParams layoutParams = qo4Var.f;
                oj8 oj8Var = qo4Var.b;
                if (qo4Var.u) {
                    qo4Var.u = false;
                    qo4Var.R = false;
                    oj8Var.R();
                    ol.r(qo4Var.T);
                }
                qo4Var.v = true;
                layoutParams.width = (int) (qo4Var.i() * qo4Var.D);
                int S = oj8Var.S();
                int o0 = oj8Var.o0();
                if (S > 0 && o0 > 0) {
                    f = o0 / S;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (qo4.j(f) * f)) * qo4Var.D);
                qo4Var.v();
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
                qo4 qo4Var = (qo4) this.b;
                zo3 F = zo3.F(qo4Var.d);
                ((SharedPreferences) F.b).edit().putFloat("scale_factor", qo4Var.C).apply();
                if (!qo4Var.G.f && !qo4Var.H.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                lo4 lo4Var = new lo4(this, arrayList);
                nva nvaVar = qo4Var.G;
                if (!nvaVar.f) {
                    arrayList.add(nvaVar);
                } else {
                    nvaVar.a(lo4Var);
                }
                nva nvaVar2 = qo4Var.H;
                if (!nvaVar2.f) {
                    arrayList.add(nvaVar2);
                    return;
                } else {
                    nvaVar2.a(lo4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
